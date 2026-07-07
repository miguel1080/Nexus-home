package br.com.gestcondominio.notification.scheduler;

import br.com.gestcondominio.core.auth.entities.User;
import br.com.gestcondominio.core.auth.enums.Role;
import br.com.gestcondominio.core.auth.repository.UserRepository;
import br.com.gestcondominio.notification.services.EmailService;
import br.com.gestcondominio.operations.inventory.enums.SituationItem;
import br.com.gestcondominio.operations.inventory.repository.ItemInventoryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class NotificationScheduler {

    private static final Logger log = LoggerFactory.getLogger(NotificationScheduler.class);

    private final ItemInventoryRepository itemInventoryRepository;
    private final EmailService emailService;
    private final UserRepository userRepository;

    public NotificationScheduler(ItemInventoryRepository itemInventoryRepository,
                                 EmailService emailService,
                                 UserRepository userRepository) {
        this.itemInventoryRepository = itemInventoryRepository;
        this.emailService = emailService;
        this.userRepository = userRepository;
    }

    @Scheduled(cron = "0 0 0 * * ?")
    public void notifyItemsInMaintenance() {
        var items = itemInventoryRepository.findBySituation(SituationItem.EM_MANUTENCAO);
        if (items.isEmpty()) {
            return;
        }

        User admin = userRepository.findAll().stream()
                .filter(u -> u.getRole() == Role.ADMIN)
                .findFirst()
                .orElse(null);

        if (admin == null) {
            log.warn("Nenhum administrador encontrado para receber o alerta de manutenção");
            return;
        }

        StringBuilder sb = new StringBuilder("Itens em manutencao:\n\n");
        for (var item : items) {
            sb.append("- ").append(item.getName())
                    .append(" (Inventario: ").append(item.getInventory().getName())
                    .append(", Quantidade: ").append(item.getQuantity()).append(")\n");
        }
        try {
            emailService.sendAttachmentEmail(admin.getEmail(), "Alerta: Itens em Manutencao",
                    sb.toString(), null, null);
        } catch (Exception e) {
            log.warn("Failed to send maintenance alert email: {}", e.getMessage());
        }
    }
}
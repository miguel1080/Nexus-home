package br.com.gestcondominio.billing.entities;

import br.com.gestcondominio.core.audit.listener.AuditEntityListener;
import jakarta.persistence.*;

@Entity
@Table(name = "receipt_lines")
@EntityListeners(AuditEntityListener.class)
public class ReceiptLine {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "receipt_id", nullable = false)
    private Receipt receipt;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "debit_notice_id", nullable = false)
    private DebitNotice debitNotice;
    @Column(nullable = false)
    private Integer paidCents;
    @Column(nullable = false)
    private String description;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Receipt getReceipt() { return receipt; }
    public void setReceipt(Receipt receipt) { this.receipt = receipt; }
    public DebitNotice getDebitNotice() { return debitNotice; }
    public void setDebitNotice(DebitNotice debitNotice) { this.debitNotice = debitNotice; }
    public Integer getPaidCents() { return paidCents; }
    public void setPaidCents(Integer paidCents) { this.paidCents = paidCents; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

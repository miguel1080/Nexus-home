import http from "./http";

export const listInventories = async () => (await http.get("/inventories")).data;
export const getInventory = async (id) => (await http.get(`/inventories/${id}`)).data;
export const createInventory = async (payload) => (await http.post("/inventories", payload)).data;
export const updateInventory = async (id, payload) => (await http.put(`/inventories/${id}`, payload)).data;
export const deleteInventory = async (id) => (await http.delete(`/inventories/${id}`)).data;

export const listInventoryItems = async () => (await http.get("/item-inventories")).data;
export const listItemsByInventoryId = async (inventoryId) => {
  const all = await listInventoryItems();
  return all.filter((item) => Number(item.inventoryId) === Number(inventoryId));
};
export const getInventoryItem = async (id) => (await http.get(`/item-inventories/${id}`)).data;
export const createInventoryItem = async (payload) => (await http.post("/item-inventories", payload)).data;
export const updateInventoryItem = async (id, payload) => (await http.put(`/item-inventories/${id}`, payload)).data;
export const deleteInventoryItem = async (id) => (await http.delete(`/item-inventories/${id}`)).data;

import http from "./http";

export const listPeople = async () => (await http.get("/people")).data;
export const getPerson = async (id) => (await http.get(`/people/${id}`)).data;
export const createPerson = async (payload) => (await http.post("/people", payload)).data;
export const updatePerson = async (id, payload) => (await http.put(`/people/${id}`, payload)).data;
export const deletePerson = async (id) => (await http.delete(`/people/${id}`)).data;

export const listResidents = async () => (await http.get("/residents")).data;
export const getResident = async (id) => (await http.get(`/residents/${id}`)).data;
export const createResident = async (payload) => (await http.post("/residents", payload)).data;
export const deleteResident = async (id) => (await http.delete(`/residents/${id}`)).data;

export const listEmployees = async () => (await http.get("/employees")).data;
export const getEmployee = async (id) => (await http.get(`/employees/${id}`)).data;
export const createEmployee = async (payload) => (await http.post("/employees", payload)).data;
export const updateEmployee = async (id, payload) => (await http.put(`/employees/${id}`, payload)).data;
export const deleteEmployee = async (id) => (await http.delete(`/employees/${id}`)).data;

export const listDependents = async () => (await http.get("/dependents")).data;
export const getDependent = async (id) => (await http.get(`/dependents/${id}`)).data;
export const createDependent = async (payload) => (await http.post("/dependents", payload)).data;
export const updateDependent = async (id, payload) => (await http.put(`/dependents/${id}`, payload)).data;
export const deleteDependent = async (id) => (await http.delete(`/dependents/${id}`)).data;

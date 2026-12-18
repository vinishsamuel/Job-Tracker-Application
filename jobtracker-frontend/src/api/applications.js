import http from "./http";
export const applicationsApi = {
  list: () => http.get("/job-applications").then((r) => r.data),
  get: (id) => http.get(`/job-applications/${id}`).then((r) => r.data),
  create: (payload) =>
    http.post("/job-applications", payload).then((r) => r.data),
  update: (id, payload) =>
    http.put(`/job-applications/${id}`, payload).then((r) => r.data),
  remove: (id) => http.delete(`/job-applications/${id}`),
};

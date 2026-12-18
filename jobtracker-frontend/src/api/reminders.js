import http from "./http";
export const remindersApi = {
  upcoming: () => http.get("/reminders/upcoming").then((r) => r.data),
  listForApplication: (id) =>
    http.get(`/job-applications/${id}/reminders`).then((r) => r.data),
  get: (id) => http.get(`/reminders/${id}`).then((r) => r.data),
  create: (applicationId, payload) =>
    http
      .post(`/job-applications/${applicationId}/reminders`, payload)
      .then((r) => r.data),
  update: (id, payload) =>
    http.put(`/reminders/${id}`, payload).then((r) => r.data),
  complete: (id) => http.patch(`/reminders/${id}/complete`).then((r) => r.data),
  remove: (id) => http.delete(`/reminders/${id}`),
};

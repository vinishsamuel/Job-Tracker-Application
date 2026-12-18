import http from "./http";
export const interviewsApi = {
  listForApplication: (id) =>
    http.get(`/job-applications/${id}/interviews`).then((r) => r.data),
  get: (id) => http.get(`/interviews/${id}`).then((r) => r.data),
  create: (applicationId, payload) =>
    http
      .post(`/job-applications/${applicationId}/interviews`, payload)
      .then((r) => r.data),
  update: (id, payload) =>
    http.put(`/interviews/${id}`, payload).then((r) => r.data),
  remove: (id) => http.delete(`/interviews/${id}`),
};

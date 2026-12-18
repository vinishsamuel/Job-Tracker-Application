import http from "./http";
export const dashboardApi = {
  summary: () => http.get("/dashboard/summary").then((r) => r.data),
  byType: () => http.get("/dashboard/applications-by-type").then((r) => r.data),
  upcomingInterviews: () =>
    http.get("/dashboard/upcoming-interviews").then((r) => r.data),
  pendingReminders: () =>
    http.get("/dashboard/pending-reminders").then((r) => r.data),
  recentApplications: () =>
    http.get("/dashboard/recent-applications").then((r) => r.data),
};

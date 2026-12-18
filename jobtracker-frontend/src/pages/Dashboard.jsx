import { Link } from "react-router-dom";
import { useAsync } from "../hooks/useAsync";
import { dashboardApi } from "../api/dashboard";
import PageHeader from "../components/common/PageHeader";
import Loading from "../components/common/Loading";
import EmptyState from "../components/common/EmptyState";
import StatusBadge from "../components/common/StatusBadge";
import { dateLabel, dateTimeLabel, initials, titleCase } from "../utils/format";
const statusColors = {
  APPLIED: "#6c78df",
  UNDER_REVIEW: "#e5a33a",
  SHORTLISTED: "#38a58a",
  INTERVIEW_SCHEDULED: "#8170d8",
  INTERVIEW_COMPLETED: "#3999bb",
  OFFER_RECEIVED: "#2caa78",
  REJECTED: "#df7777",
  WITHDRAWN: "#9ba2b3",
};
export default function Dashboard() {
  const { data: summary, loading, error } = useAsync(dashboardApi.summary, []);
  const byType = useAsync(dashboardApi.byType, []);
  const interviews = useAsync(dashboardApi.upcomingInterviews, []);
  const reminders = useAsync(dashboardApi.pendingReminders, []);
  const recent = useAsync(dashboardApi.recentApplications, []);
  const counts = summary?.applicationsByStatus || [];
  const total = summary?.totalApplications || 0;
  const active = counts
    .filter((x) => !["REJECTED", "WITHDRAWN"].includes(x.status))
    .reduce((a, x) => a + x.count, 0);
  const offers = counts.find((x) => x.status === "OFFER_RECEIVED")?.count || 0;
  const interviewCount = counts
    .filter((x) =>
      ["INTERVIEW_SCHEDULED", "INTERVIEW_COMPLETED"].includes(x.status),
    )
    .reduce((a, x) => a + x.count, 0);
  if (loading) return <Loading />;
  return (
    <>
      <PageHeader
        eyebrow="YOUR CAREER, ORGANIZED"
        title="Good things take tracking."
        subtitle="A clear view of your job search, all in one place."
        action={
          <Link to="/applications?add=1" className="btn btn-primary">
            <i className="bi bi-plus-lg me-2" />
            Add application
          </Link>
        }
      />
      {error && (
        <div className="alert alert-warning">
          Dashboard API unavailable: {error}
        </div>
      )}
      <div className="stats-grid">
        <Stat
          icon="bi-briefcase"
          label="Total applications"
          value={total}
          tone="violet"
          note="Across your job search"
        />
        <Stat
          icon="bi-lightning-charge"
          label="Active applications"
          value={active}
          tone="blue"
          note="Still in the running"
        />
        <Stat
          icon="bi-calendar-check"
          label="Interviews"
          value={interviewCount}
          tone="orange"
          note="Scheduled or completed"
        />
        <Stat
          icon="bi-trophy"
          label="Offers received"
          value={offers}
          tone="green"
          note="Your hard work paying off"
        />
      </div>
      <div className="dashboard-grid">
        <section className="surface-card status-card">
          <div className="section-head">
            <div>
              <h3>Application pipeline</h3>
              <p>How your applications are progressing</p>
            </div>
            <Link to="/applications">
              View all <i className="bi bi-arrow-up-right" />
            </Link>
          </div>
          {counts.length ? (
            <>
              <div className="pipeline-total">
                <strong>{total}</strong>
                <span>applications tracked</span>
              </div>
              <div className="pipeline-bar">
                {counts.map((x) => (
                  <span
                    key={x.status}
                    style={{
                      width: `${total ? (x.count / total) * 100 : 0}%`,
                      background: statusColors[x.status] || "#aab1c0",
                    }}
                    title={`${titleCase(x.status)}: ${x.count}`}
                  />
                ))}
              </div>
              <div className="legend-grid">
                {counts.map((x) => (
                  <div className="legend-item" key={x.status}>
                    <span
                      style={{
                        background: statusColors[x.status] || "#aab1c0",
                      }}
                    />
                    <span>{titleCase(x.status)}</span>
                    <b>{x.count}</b>
                  </div>
                ))}
              </div>
            </>
          ) : (
            <EmptyState
              icon="bi-bar-chart"
              title="Your pipeline starts here"
              text="Add your first application to see your progress."
            />
          )}
        </section>
        <section className="surface-card type-card">
          <div className="section-head">
            <div>
              <h3>By employment type</h3>
              <p>Your application mix</p>
            </div>
          </div>
          {byType.data?.length ? (
            byType.data.map((x) => (
              <div className="type-row" key={x.jobType}>
                <div>
                  <span>{titleCase(x.jobType)}</span>
                  <b>{x.count}</b>
                </div>
                <div className="type-track">
                  <i
                    style={{
                      width: `${Math.max(4, (x.count / Math.max(...byType.data.map((y) => y.count))) * 100)}%`,
                    }}
                  />
                </div>
              </div>
            ))
          ) : (
            <EmptyState
              icon="bi-pie-chart"
              title="No breakdown yet"
              text="Your job types will show up here."
            />
          )}
        </section>
      </div>
      <div className="dashboard-grid lower-grid">
        <section className="surface-card">
          <div className="section-head">
            <div>
              <h3>Recent applications</h3>
              <p>Your latest career moves</p>
            </div>
            <Link to="/applications">
              See all <i className="bi bi-arrow-up-right" />
            </Link>
          </div>
          {recent.data?.length ? (
            <div className="table-responsive">
              <table className="table app-table">
                <thead>
                  <tr>
                    <th>COMPANY / ROLE</th>
                    <th>DATE APPLIED</th>
                    <th>STATUS</th>
                  </tr>
                </thead>
                <tbody>
                  {recent.data.map((a) => (
                    <tr key={a.id}>
                      <td>
                        <div className="company-cell">
                          <div className="company-logo">
                            {initials(a.companyName)}
                          </div>
                          <div>
                            <strong>{a.companyName}</strong>
                            <small>{a.jobTitle}</small>
                          </div>
                        </div>
                      </td>
                      <td>{dateLabel(a.applicationDate)}</td>
                      <td>
                        <StatusBadge status={a.status} />
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          ) : (
            <EmptyState
              title="No applications yet"
              text="Add an application to start building your pipeline."
            />
          )}
        </section>
        <section className="surface-card">
          <div className="section-head">
            <div>
              <h3>Coming up</h3>
              <p>Interviews on your calendar</p>
            </div>
            <Link to="/interviews">
              View all <i className="bi bi-arrow-up-right" />
            </Link>
          </div>
          {interviews.data?.length ? (
            interviews.data.slice(0, 4).map((i) => (
              <div className="upcoming-item" key={i.id}>
                <div className="date-tile">
                  <b>{new Date(i.interviewDateTime).getDate()}</b>
                  <small>
                    {new Date(i.interviewDateTime).toLocaleString(undefined, {
                      month: "short",
                    })}
                  </small>
                </div>
                <div>
                  <strong>{i.interviewRound}</strong>
                  <small>
                    {i.interviewerName || "Interview"} ·{" "}
                    {dateTimeLabel(i.interviewDateTime)}
                  </small>
                </div>
                <span className="upcoming-dot" />
              </div>
            ))
          ) : (
            <EmptyState
              icon="bi-calendar2-week"
              title="Nothing scheduled"
              text="Your upcoming interviews will appear here."
            />
          )}
        </section>
      </div>
      <section className="surface-card reminders-strip">
        <div className="section-head">
          <div>
            <h3>
              <i className="bi bi-bell me-2 text-primary" />
              Reminders to keep close
            </h3>
            <p>Little nudges for your next step</p>
          </div>
          <Link to="/reminders">
            Manage reminders <i className="bi bi-arrow-up-right" />
          </Link>
        </div>
        {reminders.data?.length ? (
          <div className="reminder-mini-grid">
            {reminders.data.slice(0, 3).map((r) => (
              <div className="reminder-mini" key={r.id}>
                <i className="bi bi-alarm" />
                <div>
                  <strong>{r.title}</strong>
                  <small>{dateTimeLabel(r.reminderDateTime)}</small>
                </div>
                <StatusBadge status={r.status} />
              </div>
            ))}
          </div>
        ) : (
          <div className="subtle-empty">
            No pending reminders. Enjoy the breathing room.
          </div>
        )}
      </section>
    </>
  );
}
function Stat({ icon, label, value, tone, note }) {
  return (
    <div className="stat-card">
      <div className={`stat-icon ${tone}`}>
        <i className={`bi ${icon}`} />
      </div>
      <div className="stat-label">{label}</div>
      <div className="stat-value">{value}</div>
      <div className="stat-note">{note}</div>
    </div>
  );
}

import { useMemo, useState } from "react";
import { useSearchParams } from 'react-router-dom'
import { applicationsApi } from "../api/applications";
import { useAsync } from "../hooks/useAsync";
import { useToast } from "../context/ToastContext";
import PageHeader from "../components/common/PageHeader";
import Loading from "../components/common/Loading";
import EmptyState from "../components/common/EmptyState";
import Modal from "../components/common/Modal";
import ApplicationForm from "../components/applications/ApplicationForm";
import StatusBadge from "../components/common/StatusBadge";
import { APPLICATION_STATUSES } from "../constants";
import { dateLabel, initials, money, titleCase } from "../utils/format";
export default function Applications() {
  const { data, loading, error, refresh } = useAsync(applicationsApi.list, []);
  const [searchParams] = useSearchParams()
  const notify=useToast(),
  [modal,setModal]=useState(() => searchParams.get('add') === '1' ? {} : null),
  [saving,setSaving]=useState(false),
  [search,setSearch]=useState(''),
  [filter,setFilter]=useState('ALL')
  const rows = useMemo(
    () =>
      (data || []).filter(
        (a) =>
          (filter === "ALL" || a.status === filter) &&
          `${a.companyName} ${a.jobTitle} ${a.jobLocation || ""}`
            .toLowerCase()
            .includes(search.toLowerCase()),
      ),
    [data, filter, search],
  );
  const save = async (payload) => {
    setSaving(true);
    try {
      if (modal?.item) await applicationsApi.update(modal.item.id, payload);
      else await applicationsApi.create(payload);
      notify(modal?.item ? "Application updated" : "Application added");
      setModal(null);
      refresh();
    } catch (e) {
      notify(e.message, "error");
    } finally {
      setSaving(false);
    }
  };
  const remove = async (id) => {
    if (
      !window.confirm(
        "Delete this application? Related records may also be affected.",
      )
    )
      return;
    try {
      await applicationsApi.remove(id);
      notify("Application deleted");
      refresh();
    } catch (e) {
      notify(e.message, "error");
    }
  };
  return (
    <>
      <PageHeader
        eyebrow="YOUR OPPORTUNITIES"
        title="Applications"
        subtitle="Keep every opportunity moving forward."
        action={
          <button className="btn btn-primary" onClick={() => setModal({})}>
            <i className="bi bi-plus-lg me-2" />
            Add application
          </button>
        }
      />
      <div className="surface-card list-card">
        <div className="list-toolbar">
          <div className="search-box">
            <i className="bi bi-search" />
            <input
              value={search}
              onChange={(e) => setSearch(e.target.value)}
              placeholder="Search company, role or location…"
            />
          </div>
          <select
            className="form-select filter-select"
            value={filter}
            onChange={(e) => setFilter(e.target.value)}
          >
            <option value="ALL">All statuses</option>
            {APPLICATION_STATUSES.map((s) => (
              <option key={s} value={s}>
                {titleCase(s)}
              </option>
            ))}
          </select>
          <span className="result-count">{rows.length} results</span>
        </div>
        {loading ? (
          <Loading />
        ) : error ? (
          <div className="alert alert-warning m-3">{error}</div>
        ) : rows.length ? (
          <div className="table-responsive">
            <table className="table app-table align-middle">
              <thead>
                <tr>
                  <th>COMPANY / ROLE</th>
                  <th>LOCATION</th>
                  <th>TYPE</th>
                  <th>SALARY</th>
                  <th>APPLIED</th>
                  <th>STATUS</th>
                  <th></th>
                </tr>
              </thead>
              <tbody>
                {rows.map((a) => (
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
                    <td>{a.jobLocation || "—"}</td>
                    <td>{titleCase(a.jobType) || "—"}</td>
                    <td>{money(a.salary)}</td>
                    <td>{dateLabel(a.applicationDate)}</td>
                    <td>
                      <StatusBadge status={a.status} />
                    </td>
                    <td>
                      <div className="row-actions">
                        <button
                          title="Edit"
                          onClick={() => setModal({ item: a })}
                        >
                          <i className="bi bi-pencil" />
                        </button>
                        <button title="Delete" onClick={() => remove(a.id)}>
                          <i className="bi bi-trash3" />
                        </button>
                      </div>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        ) : (
          <EmptyState
            icon="bi-briefcase"
            title="No matching applications"
            text="Try changing your search, or add a new opportunity."
          />
        )}
      </div>
      {modal && (
        <Modal
          title={modal.item ? "Edit application" : "Add an application"}
          onClose={() => setModal(null)}
          wide
        >
          <ApplicationForm
            initial={modal.item}
            onSubmit={save}
            onCancel={() => setModal(null)}
            saving={saving}
          />
        </Modal>
      )}
    </>
  );
}

import { useState } from "react";
import { APPLICATION_STATUSES, JOB_TYPES } from "../../constants";
const blank = {
  companyName: "",
  jobTitle: "",
  jobDescription: "",
  jobLocation: "",
  jobType: "FULL_TIME",
  salary: "",
  applicationDate: new Date().toISOString().slice(0, 10),
  status: "APPLIED",
  jobPostingUrl: "",
  notes: "",
};
export default function ApplicationForm({
  initial,
  onSubmit,
  onCancel,
  saving,
}) {
  const [form, setForm] = useState({
    ...blank,
    ...initial,
    salary: initial?.salary ?? "",
  });
  const [error, setError] = useState("");
  const change = (e) => setForm({ ...form, [e.target.name]: e.target.value });
  const submit = async (e) => {
    e.preventDefault();
    if (!form.companyName.trim() || !form.jobTitle.trim()) {
      setError("Company and job title are required.");
      return;
    }
    setError("");
    await onSubmit({
      ...form,
      salary: form.salary === "" ? null : Number(form.salary),
    });
  };
  return (
    <form onSubmit={submit}>
      <div className="form-grid">
        <div className="field">
          <label>
            Company name <b>*</b>
          </label>
          <input
            className="form-control"
            name="companyName"
            value={form.companyName}
            onChange={change}
            placeholder="e.g. Acme Inc."
            required
          />
        </div>
        <div className="field">
          <label>
            Job title <b>*</b>
          </label>
          <input
            className="form-control"
            name="jobTitle"
            value={form.jobTitle}
            onChange={change}
            placeholder="e.g. Product Designer"
            required
          />
        </div>
        <div className="field">
          <label>Location</label>
          <input
            className="form-control"
            name="jobLocation"
            value={form.jobLocation || ""}
            onChange={change}
            placeholder="Remote / City"
          />
        </div>
        <div className="field">
          <label>Employment type</label>
          <select
            className="form-select"
            name="jobType"
            value={form.jobType || "FULL_TIME"}
            onChange={change}
          >
            {JOB_TYPES.map((x) => (
              <option key={x} value={x}>
                {x.replaceAll("_", " ")}
              </option>
            ))}
          </select>
        </div>
        <div className="field">
          <label>Salary (INR)</label>
          <input
            className="form-control"
            type="number"
            min="0"
            name="salary"
            value={form.salary}
            onChange={change}
            placeholder="e.g. 1200000"
          />
        </div>
        <div className="field">
          <label>Application date</label>
          <input
            className="form-control"
            type="date"
            name="applicationDate"
            value={form.applicationDate || ""}
            onChange={change}
          />
        </div>
        <div className="field">
          <label>Current status</label>
          <select
            className="form-select"
            name="status"
            value={form.status || "APPLIED"}
            onChange={change}
          >
            {APPLICATION_STATUSES.map((x) => (
              <option key={x} value={x}>
                {x.replaceAll("_", " ")}
              </option>
            ))}
          </select>
        </div>
        <div className="field">
          <label>Job posting URL</label>
          <input
            className="form-control"
            type="url"
            name="jobPostingUrl"
            value={form.jobPostingUrl || ""}
            onChange={change}
            placeholder="https://…"
          />
        </div>
        <div className="field field-full">
          <label>Job description</label>
          <textarea
            className="form-control"
            rows="3"
            name="jobDescription"
            value={form.jobDescription || ""}
            onChange={change}
            placeholder="A few details about the role…"
          />
        </div>
        <div className="field field-full">
          <label>Personal notes</label>
          <textarea
            className="form-control"
            rows="2"
            name="notes"
            value={form.notes || ""}
            onChange={change}
            placeholder="Follow-up details, contacts, thoughts…"
          />
        </div>
      </div>
      {error && <div className="form-error">{error}</div>}
      <div className="form-actions">
        <button type="button" className="btn btn-light" onClick={onCancel}>
          Cancel
        </button>
        <button className="btn btn-primary" disabled={saving}>
          {saving ? "Saving…" : "Save application"}{" "}
          <i className="bi bi-arrow-right ms-1" />
        </button>
      </div>
    </form>
  );
}

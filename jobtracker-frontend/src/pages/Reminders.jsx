import { useState } from 'react'
import { remindersApi } from '../api/reminders'
import { applicationsApi } from '../api/applications'
import { useAsync } from '../hooks/useAsync'
import { useToast } from '../context/ToastContext'
import PageHeader from '../components/common/PageHeader'
import Loading from '../components/common/Loading'
import EmptyState from '../components/common/EmptyState'
import Modal from '../components/common/Modal'
import StatusBadge from '../components/common/StatusBadge'
import { REMINDER_TYPES, REMINDER_STATUSES } from '../constants'
import { dateTimeLabel, titleCase } from '../utils/format'
const fresh={title:'',description:'',reminderDateTime:'',reminderType:'FOLLOW_UP',status:'PENDING'}
export default function Reminders(){
 const {data,loading,error,refresh}=useAsync(remindersApi.upcoming,[])
 const apps=useAsync(applicationsApi.list,[])
 const notify=useToast(),[modal,setModal]=useState(false),[form,setForm]=useState(fresh),[editing,setEditing]=useState(null),[applicationId,setApplicationId]=useState(''),[saving,setSaving]=useState(false)
 const change=e=>setForm({...form,[e.target.name]:e.target.value})
 const create=()=>{setEditing(null);setForm(fresh);setApplicationId('');setModal(true)}
 const edit=r=>{setEditing(r.id);setApplicationId(String(r.jobApplicationId||''));setForm({...r,reminderDateTime:r.reminderDateTime?.slice(0,16)||''});setModal(true)}
 const save=async e=>{e.preventDefault();if(!editing&&!applicationId){notify('Select an application for this reminder.','error');return}setSaving(true);try{if(editing)await remindersApi.update(editing,form);else await remindersApi.create(Number(applicationId),form);notify(editing?'Reminder updated':'Reminder created');setModal(false);refresh()}catch(e){notify(e.message,'error')}finally{setSaving(false)}}
 const complete=async id=>{try{await remindersApi.complete(id);notify('Reminder marked complete');refresh()}catch(e){notify(e.message,'error')}}
 const remove=async id=>{if(!confirm('Delete this reminder?'))return;try{await remindersApi.remove(id);notify('Reminder deleted');refresh()}catch(e){notify(e.message,'error')}}
 return <><PageHeader eyebrow="YOUR PERSONAL NUDGES" title="Reminders" subtitle="Never miss a follow-up or an important date." action={<button className="btn btn-primary" onClick={create}><i className="bi bi-plus-lg me-2"/>New reminder</button>}/>
 <div className="reminder-summary"><div><i className="bi bi-bell"/> <strong>{(data||[]).length}</strong><span>upcoming reminders</span></div><small>Stay one step ahead of your next opportunity.</small></div>
 <div className="surface-card reminder-list">{loading?<Loading/>:error?<div className="alert alert-warning m-3">{error}</div>:data?.length?data.map(r=><div className="reminder-row" key={r.id}><div className="reminder-icon"><i className="bi bi-alarm"/></div><div className="reminder-info"><div className="interview-title-line"><h4>{r.title}</h4><StatusBadge status={r.status}/></div><p>{dateTimeLabel(r.reminderDateTime)} <span>·</span> {titleCase(r.reminderType)}</p>{r.description&&<small>{r.description}</small>}</div><div className="reminder-actions">{r.status==='PENDING'&&<button className="complete-btn" onClick={()=>complete(r.id)}><i className="bi bi-check2"/> Complete</button>}<div className="row-actions"><button onClick={()=>edit(r)} title="Edit"><i className="bi bi-pencil"/></button><button onClick={()=>remove(r.id)} title="Delete"><i className="bi bi-trash3"/></button></div></div></div>):<EmptyState icon="bi-bell" title="All clear for now" text="Create a reminder for your next follow-up, interview or deadline."/>}</div>
 {modal&&<Modal title={editing?'Edit reminder':'Create a reminder'} onClose={()=>setModal(false)}><form onSubmit={save}><div className="field mb-3"><label>Reminder title *</label><input required className="form-control" name="title" value={form.title} onChange={change} placeholder="e.g. Follow up with recruiter"/></div>{!editing&&<div className="field mb-3"><label>Related application *</label><select className="form-select" value={applicationId} onChange={e=>setApplicationId(e.target.value)} required><option value="">Select a company…</option>{(apps.data||[]).map(a=><option value={a.id} key={a.id}>{a.companyName} — {a.jobTitle}</option>)}</select></div>}<div className="field mb-3"><label>Date and time *</label><input required type="datetime-local" className="form-control" name="reminderDateTime" value={form.reminderDateTime} onChange={change}/></div><div className="form-grid"><div className="field"><label>Type</label><select className="form-select" name="reminderType" value={form.reminderType} onChange={change}>{REMINDER_TYPES.map(x=><option key={x}>{x}</option>)}</select></div><div className="field"><label>Status</label><select className="form-select" name="status" value={form.status||'PENDING'} onChange={change}>{REMINDER_STATUSES.map(x=><option key={x}>{x}</option>)}</select></div><div className="field field-full"><label>Description</label><textarea className="form-control" rows="3" name="description" value={form.description||''} onChange={change} placeholder="Add a little context…"/></div></div><div className="form-actions"><button type="button" className="btn btn-light" onClick={()=>setModal(false)}>Cancel</button><button className="btn btn-primary" disabled={saving}>{saving?'Saving…':'Save reminder'}</button></div></form></Modal>}</>
}

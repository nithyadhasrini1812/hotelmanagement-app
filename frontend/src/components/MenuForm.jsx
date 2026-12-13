import { useState } from "react";

const emptyForm = { foodname: "", category: "", price: "" };

function MenuForm({ initial, onSave, onCancel }) {
  const [form, setForm] = useState(
    initial
      ? { foodname: initial.foodname, category: initial.category, price: initial.price }
      : emptyForm
  );

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    const ok = await onSave(form);
    if (ok && !initial) setForm(emptyForm); // clear after adding
  };

  return (
    <form className="card menu-form" onSubmit={handleSubmit}>
      <h3>{initial ? `Edit menu #${initial.id}` : "Add menu"}</h3>
      <input name="foodname" placeholder="foodName" value={form.foodname} onChange={handleChange} required />
      <input name="category" type="text" placeholder="Category" value={form.category} onChange={handleChange} required />
      <input name="price" type="number" placeholder="Price" value={form.price} onChange={handleChange} required />
      <div className="row">
        <button type="submit">{initial ? "Update" : "Add"}</button>
        {initial && (
          <button type="button" className="secondary" onClick={onCancel}>Cancel</button>
        )}
      </div>
    </form>
  );
}

export default MenuForm
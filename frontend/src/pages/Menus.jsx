import { useCallback, useEffect, useState } from "react";
import api from "../api/axios";
import { useAuth } from "../context/AuthContext";
import MenuForm from "../components/MenuForm";
function Menus() {
  const { isAdmin } = useAuth();
  const [menus, setMenus] = useState([]);
  const [editing, setEditing] = useState(null);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);

  const loadMenus = useCallback(async () => {
    try {
      const { data } = await api.get("/menus");
      setMenus(data);
      setError("");
    } catch {
      setError("Could not load menus");
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    // eslint-disable-next-line react-hooks/set-state-in-effect
    loadMenus();
  }, [loadMenus]);

  const handleSave = async (menu) => {
    try {
      if (editing) {
        await api.put(`/menus/${editing.id}`, menu);
      } else {
        await api.post("/menus", menu);
      }
      setEditing(null);
      await loadMenus();
      return true;
    } catch (err) {
      setError(err.response?.status === 403 ? "Only admins can do this" : "Save failed");
      return false;
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Delete this menu?")) return;
    try {
      await api.delete(`/menus/${id}`);
      await loadMenus();
    } catch (err) {
      setError(err.response?.status === 403 ? "Only admins can do this" : "Delete failed");
    }
  };

  return (
    <div>
      <h2>Menus</h2>
      {error && <p className="error">{error}</p>}

      {isAdmin && (
        <MenuForm
          key={editing?.id ?? "new"}
          initial={editing}
          onSave={handleSave}
          onCancel={() => setEditing(null)}
        />
      )}

      {loading ? (
        <p>Loading...</p>
      ) : menus.length === 0 ? (
        <p>No menu yet.</p>
      ) : (
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>FoodName</th>
              <th>Category</th>
              <th>Price</th>
              {isAdmin && <th>Actions</th>}
            </tr>
          </thead>
          <tbody>
            {menus.map((menu) => (
              <tr key={menu.id}>
                <td>{menu.id}</td>
                <td>{menu.foodname}</td>
                <td>{menu.category}</td>
                <td>{menu.price}</td>
                {isAdmin && (
                  <td className="row">
                    <button className="secondary" onClick={() => setEditing(menu)}>Edit</button>
                    <button className="danger" onClick={() => handleDelete(menu.id)}>Delete</button>
                  </td>
                )}
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

export default Menus
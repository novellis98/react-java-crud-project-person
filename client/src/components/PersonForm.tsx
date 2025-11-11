import { useState, useEffect } from "react";
import type { Person } from "../hooks/UsePerson";

interface PersonFormProps {
  onSave: (
    person: Omit<Person, "id">,
    editingId: number | null
  ) => Promise<void>;
  editingPerson: Person | null;
  cancelEdit: () => void;
}

export function PersonForm({
  onSave,
  editingPerson,
  cancelEdit,
}: PersonFormProps) {
  const [name, setName] = useState<string>("");
  const [age, setAge] = useState<string>("");

  useEffect(() => {
    if (editingPerson) {
      setName(editingPerson.name);
      setAge(String(editingPerson.age));
    } else {
      setName("");
      setAge("");
    }
  }, [editingPerson]);

  async function handleSubmit() {
    if (!name || !age) {
      alert("Compila tutti i campi!");
      return;
    }

    await onSave(
      { name, age: Number(age) },
      editingPerson ? editingPerson.id : null
    );
    setName("");
    setAge("");
  }

  return (
    <div className="bg-gray-300 shadow-md rounded-xl p-6 w-80 flex flex-col gap-3 mb-10">
      <h2 className="text-center text-xl font-semibold text-gray-700 mb-2">
        {editingPerson ? "Modifica Persona" : "Aggiungi una Persona"}
      </h2>

      <input
        type="text"
        placeholder="Nome"
        value={name}
        onChange={(e) => setName(e.target.value)}
        className="border rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-blue-400"
      />
      <input
        type="number"
        placeholder="Età"
        value={age}
        onChange={(e) => setAge(e.target.value)}
        className="border rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-blue-400"
      />

      <div className="flex justify-between gap-3">
        <button
          className={`${
            editingPerson
              ? "bg-yellow-500 hover:bg-yellow-600"
              : "bg-green-500 hover:bg-green-600"
          } text-white font-semibold py-2 rounded-lg w-full transition duration-200 cursor-pointer`}
          onClick={handleSubmit}
        >
          {editingPerson ? "Salva Modifica" : "Aggiungi Persona"}
        </button>

        {editingPerson && (
          <button
            onClick={cancelEdit}
            className="bg-gray-500 hover:bg-gray-600 text-white font-semibold py-2 rounded-lg w-1/3 transition duration-200 cursor-pointer"
          >
            Annulla
          </button>
        )}
      </div>
    </div>
  );
}

import { useState } from "react";
import "./App.css";

import { PersonList } from "./components/PersonList";
import { PersonForm } from "./components/personForm";
import { usePersons, type Person } from "./hooks/UsePerson";

function App() {
  const { persons, createPerson, updatePerson, deletePerson } = usePersons();
  const [editingPerson, setEditingPerson] = useState<Person | null>(null);

  async function handleSave(
    person: Omit<Person, "id">,
    editingId: number | null
  ) {
    if (editingId) await updatePerson(editingId, person);
    else await createPerson(person);
    setEditingPerson(null);
  }

  return (
    <div className="min-h-screen bg-gray-600 flex flex-col items-center py-10">
      <PersonForm
        onSave={handleSave}
        editingPerson={editingPerson}
        cancelEdit={() => setEditingPerson(null)}
      />
      <PersonList
        persons={persons}
        onEdit={setEditingPerson}
        onDelete={deletePerson}
      />
    </div>
  );
}

export default App;

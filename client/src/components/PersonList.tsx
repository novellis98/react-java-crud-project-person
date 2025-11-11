import type { Person } from "../hooks/UsePerson";

interface PersonListProps {
  persons: Person[];
  onEdit: (person: Person) => void;
  onDelete: (id: number) => void;
}

export function PersonList({ persons, onEdit, onDelete }: PersonListProps) {
  return (
    <div className="bg-gray-300 shadow-md rounded-xl p-6 w-96">
      <h3 className="text-2xl font-bold text-gray-700 text-center mb-4">
        Persone
      </h3>
      <ul className="divide-y divide-gray-200">
        {persons.length > 0 ? (
          persons.map((person) => (
            <li
              key={person.id}
              className="py-2 px-3 flex justify-between items-center hover:bg-gray-50 rounded transition"
            >
              <div>
                <span className="font-medium text-gray-800">{person.name}</span>{" "}
                <span className="text-gray-500">– {person.age} anni</span>
              </div>
              <div className="flex gap-2">
                <button
                  onClick={() => onEdit(person)}
                  className="bg-yellow-500 hover:bg-yellow-600 text-white text-sm font-semibold px-3 py-1 rounded-lg transition duration-200 cursor-pointer"
                >
                  Modifica
                </button>
                <button
                  onClick={() => onDelete(person.id)}
                  className="bg-red-500 hover:bg-red-600 text-white text-sm font-semibold px-3 py-1 rounded-lg transition duration-200 cursor-pointer"
                >
                  Elimina
                </button>
              </div>
            </li>
          ))
        ) : (
          <p className="text-gray-500 text-center py-2">
            Nessuna persona salvata.
          </p>
        )}
      </ul>
    </div>
  );
}

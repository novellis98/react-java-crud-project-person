import { useEffect, useState } from "react";

export interface Person {
  id: number;
  name: string;
  age: number;
}

export function usePersons() {
  const [persons, setPersons] = useState<Person[]>([]);
  const [loading, setLoading] = useState<boolean>(false);
  const url = "http://localhost:8081/api/persons";
  async function viewPersons(): Promise<void> {
    setLoading(true);
    try {
      const response = await fetch(url);
      if (!response.ok) throw new Error("Errore nel caricamento dei dati");
      const data: Person[] = await response.json();
      setPersons(data);
    } catch (err) {
      console.error(err);
    } finally {
      setLoading(false);
    }
  }

  async function createPerson(person: Omit<Person, "id">) {
    await fetch(url, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(person),
    });
    await viewPersons();
  }

  async function updatePerson(id: number, person: Omit<Person, "id">) {
    await fetch(`${url}/${id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(person),
    });
    await viewPersons();
  }

  async function deletePerson(id: number) {
    if (window.confirm("Sei sicuro di voler eliminare questa persona?")) {
      await fetch(`${url}/${id}`, {
        method: "DELETE",
      });
      await viewPersons();
    }
  }

  useEffect(() => {
    void viewPersons();
  }, []);

  return {
    persons,
    loading,
    createPerson,
    updatePerson,
    deletePerson,
    refresh: viewPersons,
  };
}

export {};

interface LibraryItem {
  id: number;
  title: string;
  author: string;
  copies: number;
  isbn?: string;
}

// Derived types, no properties retyped
type NewItem = Omit<LibraryItem, "id">;
type ItemUpdate = Partial<NewItem>;
type ItemSummary = Pick<LibraryItem, "title" | "author">;
type CatalogRecord = Readonly<Required<LibraryItem>>;

// Labelled tuple
type Loan = [itemId: number, borrower: string, days: number];

const inventory: LibraryItem[] = [];
let nextId = 1;

function addItem(item: NewItem): LibraryItem {
  const created: LibraryItem = { id: nextId++, ...item };
  inventory.push(created);
  return created;
}

function updateItem(id: number, changes: ItemUpdate): LibraryItem | undefined {
  const current = inventory.find((i) => i.id === id);
  if (!current) return undefined;

  const merged: LibraryItem = { ...current, ...changes };
  inventory[inventory.indexOf(current)] = merged;
  return merged;
}

function getField<K extends keyof LibraryItem>(item: LibraryItem, key: K): LibraryItem[K] {
  return item[key];
}

function toSummary(item: LibraryItem): ItemSummary {
  return { title: item.title, author: item.author };
}

function toCatalogRecord(item: LibraryItem): CatalogRecord {
  return { ...item, isbn: item.isbn ?? "N/A" };
}

// 1. Add items
addItem({ title: "Clean Code", author: "Robert C. Martin", copies: 3, isbn: "9780132350884" });
addItem({ title: "Refactoring", author: "Martin Fowler", copies: 2 });

console.log("Inventory:");
for (const item of inventory) {
  const s = toSummary(item);
  console.log(`${item.id}. ${s.title} by ${s.author} (${getField(item, "copies")} copies)`);
}

// 2. Update copies with Partial
const updated = updateItem(2, { copies: 5 });
console.log(`Updated copies of "${updated?.title}": ${updated?.copies}`);

// 3. Loans as tuples
const loans: Loan[] = [
  [1, "Amit", 14],
  [2, "Priya", 7],
];

console.log("Loans:");
for (const [itemId, borrower, days] of loans) {
  const title = inventory.find((i) => i.id === itemId)?.title;
  console.log(`${borrower} borrowed "${title}" for ${days} days`);
}

// 4. Read-only catalog record
const second = inventory[1];
if (second) {
  const record = toCatalogRecord(second);
  console.log(`Catalog Record: ${record.id} | ${record.title} | ISBN: ${record.isbn}`);
  // record.copies = 10; // Error: Cannot assign to 'copies' because it is a read-only property.
}
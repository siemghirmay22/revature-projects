export {};

interface Vehicle {
  id?: number;
  brand?: string;
  model?: string;
}

type RegisteredVehicle = Required<Vehicle>;
type LockedVehicle = Readonly<RegisteredVehicle>;

const vehicle: LockedVehicle = { id: 101, brand: "Toyota", model: "Innova" };

console.log(`Vehicle ID: ${vehicle.id}`);
console.log(`Vehicle Brand: ${vehicle.brand}`);
console.log(`Vehicle Model: ${vehicle.model}`);

// vehicle.brand = "Honda";
// error TS2540: Cannot assign to 'brand' because it is a read-only property.
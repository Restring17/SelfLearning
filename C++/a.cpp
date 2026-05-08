#include <iostream>
#include <string>
using namespace std;
int main() {
	// Get the zone and number of tickets from the user.
	string zone;
	int numero_entradas;
	cout << "Enter the zone: ";
	cin >> zone;
	cout << "Enter the number of tickets: ";
	cin >> numero_entradas;
	// Calculate the price of the tickets.
	float precio = (zone == "V" ? 350.00 : zone == "P" ? 130.00 : zone == "PO" ? 50.00 : 0.00);
	float precioTotal = precio * numero_entradas;
	// Calculate the discount.
	float descuento = (numero_entradas >= 6 && numero_entradas <= 9 ? precioTotal * 0.05 : (numero_entradas >= 10 && numero_entradas <= 12 ? precioTotal * 0.075 :
																							(numero_entradas > 12 ? precioTotal * 0.10 : 0.00)));
	// Ask the user if they are a member.
	string socio;
	cout << "Are you a member? (y/n) ";
	cin >> socio;
	// Calculate the member discount.
	float socio_p = (socio == "y" ? (numero_entradas >= 6 && numero_entradas <= 9 ? precioTotal * 0.02 : (numero_entradas >= 10 && numero_entradas <= 12 ? precioTotal * 0.04 :
																										  (numero_entradas > 12 ? precioTotal * 0.06 : 0.00))) : 0.00);
	// Apply the member discount.
	precioTotal = precioTotal - socio_p;
	// Calculate the final price.
	float precioFinal = precioTotal - descuento;
	// Print the final price.
	cout << "The final price is: " << precioFinal << endl;
	return 0;
}

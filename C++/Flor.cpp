#include <iostream>


using namespace std;


int main()
{
	char zona, identificador;
	int numero_entradas;
	char socio;
	
	cout << "ingrese la zona elegida (V = Vip, P = Platea, F = Popular:" << endl;
	cin >> zona;
	zona = toupper(zona);
	
	cout << "ingrese el numero de entradas:";
	cin >> numero_entradas;
	
	cout << "ingrese si es socio = (S = si, N = no):";
	cin >> socio;
	
	float precio = (zona == 'V' ? 350.00 : zona == 'P' ? 130.00 : zona == 'F' ? 50.00 : 0.00);
		float precioWEntradas = precio * numero_entradas;
	
	
	float descuento = (numero_entradas >= 6 && numero_entradas <= 9 ? precioWEntradas * 0.05 : (numero_entradas >= 10 && numero_entradas <= 12 ? precioWEntradas * 0.075 :
																					   (numero_entradas > 12 ? precioWEntradas * 0.10 : 0.00)));
	
	float socio_p = ((socio == 'S' ? precioWEntradas * 0.08 :  precioWEntradas * 0.00 ));
	
	float precioTotal = (precioWEntradas - descuento) - socio_p;
	
	cout << "Precio total a pagar:" << precioTotal << endl;
	
	system("pause>NULL");
	
	return 0;
	
}

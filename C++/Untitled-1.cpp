#include <iostream>


using namespace std;


int main()
{
    char zona, identificador;
    int numero_entradas;
    char socio;

    cout << "ingrese la zona elegida (V = Vip, P = Platea, PO = Popular:" << endl;
    cin >> zona;
    zona = toupper(zona);

    cout << "ingrese el numero de entradas:";
    cin >> numero_entradas;

    cout << "ingrese si es socio = (S = si, N = no):";
    cin >> socio;

    float precio = (zona == 'V' ? 350.00 : (zona == 'P' ? 130.00 : 50.00));



    float descuento = ((numero_entradas <= 6 && numero_entradas >= 3 ? precio * 0.05 : (numero_entradas >= 7 && numero_entradas <= 9 ? precio * 0.075 : (numero_entradas > 9 ? precio * 0.10 : 0.00))));

    float socio_p = ((socio == 'S' ? precio * 0.80 :  precio * 0.00));

    float precioTotal = (precio - descuento) - socio_p;

    cout << "Precio total a pagar:" << precioTotal << endl;

    system("pause>NULL");

    return 0;

}
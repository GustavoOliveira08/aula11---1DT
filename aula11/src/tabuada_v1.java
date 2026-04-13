import  static java.lang.IO.*;
void main() {
    IO.println("--- TABUADA ---");
    int num = Integer.parseInt(readln("Digite um numero da tabuada: "));

    //Vamos usar o loop while - enquanto
    //valor inicial loop
    int i = 1;
    while (i <= 10) {
        IO.println(i+ " x " +num +" = " +(i * num));
        i++;
    }
}

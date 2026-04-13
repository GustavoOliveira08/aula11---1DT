import  static java.lang.IO.*;
void main() {
    IO.println("--- TABUADA ---");
    int num = Integer.parseInt(readln("Digite um numero da tabuada: "));

    //Vamos usar o loop while - enquanto
    //valor inicial loop
    for (int i= 1; i<=10; i++) {
        IO.println(i+ " x " +num +" = " +(i * num));
    }
}
import static java.lang.IO.*;

void main() {
    println("Digite de 1 à 10");
    int soma=0,maior=0,menor=0,par=0, impar = 0;
    for (int i = 1; i <= 10; i++) {
        int num = Integer.parseInt(readln("Digite: "));
        soma += num;
        if (num % 2 == 0){
            par +=1;
        }else{
            impar +=1;
        }
        maior = num;
        menor = num;
        if (num > num){
            maior = num;
        }else if (num < menor){
            menor = num;
        }
    }

    IO.println("SOMA: " + soma);
    IO.println("MÉDIA: " +soma/10);
    IO.println("MAIOR: " +maior);
    IO.println("MENOR: " +menor);
    IO.println("PARES: " + par);
    IO.println("IMPARES: " +impar);
}
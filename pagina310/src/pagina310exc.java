void main()throws InterruptedException {
    IO.println("Pressione ENTER");
    IO.readln();
    int soma = 0;
    int i = 1;
    while(i <= 100){
        soma += i;
        i++;
        Thread.sleep(50);
        IO.print(" Soma = " + soma);
    }
}
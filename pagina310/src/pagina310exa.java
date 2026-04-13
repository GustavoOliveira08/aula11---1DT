void main()throws InterruptedException {
    IO.println("Pressione ENTER");
    IO.readln();
    for (int i = 15; i <= 200; i++){
        IO.println(i + "^2"+ " = " + (Math.pow(i,2)));
        Thread.sleep(50);
    }
}

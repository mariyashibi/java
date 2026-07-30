class ComplexMain {
    public static void main(String[] args) {
        Complex c1 = new Complex();
        Complex c2 = new Complex();

        c1.input();
        c2.input();

        Complex result = c1.add(c2);
        result.display();
    }
}

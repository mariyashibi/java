class productsmain {
    public static void main(String[] args) {

        products obj1 = new products();
        products obj2 = new products();
        products obj3 = new products();

        obj1.getData();
        obj2.getData();
        obj3.getData();

        products.display(obj1, obj2, obj3);
    }
}

public static class GenClass<T> {
    // Here, T is a type parameter that will be replaced by a real (concrete) type when an object of type Myclass is created.
T obj;
GenClass(T obj){
    this.obj = obj;
}
T getObject(){
    return obj;
}
}
 public static void main(String[] args){
        Integer i = 20;
        GenClass<Integer> obj = new GenClass<Integer>(i);
     System.out.println(obj.getObject());

     Double d= 20.25;
     GenClass<Double> obj2 = new GenClass<Double>(d);
     System.out.println(obj2.getObject());

     String str = "Scientech Easy";
     GenClass<String> obj3 = new GenClass<String>(str);
     System.out.println("Stored value: " +obj3.getObject());
    }


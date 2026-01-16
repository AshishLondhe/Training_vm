import com.tickets.Developer;
import com.tickets.Tester;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException {
        Class c=Class.forName("com.tickets.Ticket");
        Field[]fields=c.getDeclaredFields();
//        for(Field f:fields){
//            System.out.println("Field name: "+f.getName());
//            System.out.println("Field type: "+f.getType().getName());
//            System.out.println("Field modifiers: "+f.getModifiers());
//        }
//        Arrays.asList(fields).forEach(System.out::println);
//        Arrays.asList(fields).forEach(f->System.out.printf("Name:%s\t Type:%s\n",f.getName(),f.getType().getName()));
//        Arrays.asList(fields).forEach(f->System.out.printf("Name: %-20s\t Type: %-20s\t Modifier: %s\n",f.getName(),f.getType().getName(), f.getModifiers()));
//      for method
//        Method[]methods=c.getDeclaredMethods();
//        Arrays.asList(methods).forEach(m->System.out.println(m.getName()+" "+m.getReturnType()));

        //get the custom annotation details
        Annotation[]annotations=c.getDeclaredAnnotations();
////        Arrays.asList(annotations).forEach(a->System.out.println(a.getClass()));
//        Arrays.asList(annotations).stream()
//                .filter(a->a instanceof Developer)
//                .map(a->(Developer)a)
//                .forEach(a->System.out.println(a.id()+","+a.name()+","+a.designation()));
        Arrays.asList(annotations).stream()
                .filter(a->a instanceof Tester)
                .map(a->(Tester)a)
                .forEach(a->System.out.println(a.id()+","+a.name()+","+a.designation()));

    }
}
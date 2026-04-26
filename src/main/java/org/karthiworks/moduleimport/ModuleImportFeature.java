package org.karthiworks.moduleimport;

//pakcage import
/*import java.io.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;*/

//module import
import module java.base;
import module java.sql;

public class ModuleImportFeature {

    void main() throws FileNotFoundException, IOException {

        List<String> names = new ArrayList<>();
        names.add("ram");
        names.add("seeta");

        Map<String, Integer> nameLenght = new HashMap<>();

        for (String name : names) {
            nameLenght.put(name, name.length());
        }

        Set<Integer> numbers = IntStream.range(1, 10).boxed().collect(Collectors.toSet());
        System.out.println("Numbers set:" + numbers);

        Random random = new Random();
        System.out.println("Random number: " + random.nextInt(100));

        File tempFile = new File("I:\\logs\\Details.txt");
        BufferedReader bf = new BufferedReader(new FileReader(tempFile));
        bf.close();

        BigInteger bigInt = new BigInteger("12345678901234567890");
        BigDecimal bigDecimal = new BigDecimal("12345.12345");
        System.out.println(bigInt + "====" + bigDecimal);


    }
}


import java.util.Random;

class UniversalArray{

    // 1. Ստեղծել UniversalArray դասը, որը կազմված կլինի size և arrayUniv դաշտերից,
    // որտեղ size-ը int տիպի է, իսկ arrayUniv-ը զանգված է, որը մենք օգտագործելու ենք մեր դասում՝ int [] arrayUniv։

    private int size;
    private int []arrayUniv;
    int count = 0;

    //2.Ստեղծել կոնստրուկտոր, որը որպես արգումենտ կստանա ստեղծվելիք զանգվածի չափը, 
    //որը պետք է վերագրել  size դաշտին,որից հետո  size  երկարությամբ  դինամիկ զանգվածը պետք է վերագրել
    // arrayUniv դաշտին։

    UniversalArray(int size){
        setSize(size);
        this.arrayUniv = new int[size];
    }

    public int getSize(){
        return size;
    }

    public int[] getArrayUniv(){
        return arrayUniv;
    }

    public void setSize(int size){
        if(size < 0) size = 0;
        this.size = size;
    }

    public void setArrayUniv(int [] arrayUniv){
        this.arrayUniv = arrayUniv;
    }

    //3. Ստեղծել initArray և printArray ֆունկցիաները։ initArray-ը պետք է 1-20 պատահկան թվեր վերագրի 
    //զանգվածի էլեմետներին,իսկ printArray-ը պետք է տպի զանգվածի էլեմետները։
    
    public void initArray(){

        Random rand = new Random();

        for(int i = 0; i < arrayUniv.length; ++i){
            arrayUniv[i] = rand.nextInt(1, 21);  
            count++;          
        }

    }

    public void printArray(){
        for(int i = 0; i < arrayUniv.length; ++i){
            System.out.print(arrayUniv[i] + " ");
        }
    }

    //5. Ստեղծել min , max ֆունկցիաները ,որոնք կվերադարձնեն զանգվածի համապատասխան մեծ և փոքր էլեմենտները։

    public int min(){

        int min = arrayUniv[0];

        for(int i = 0; i < size; ++i){
            if(min > arrayUniv[i]) min = arrayUniv[i];
        }

        return min;
    }

    public int max(){

        int max = arrayUniv[0];

        for(int i = 0; i < size; ++i){
            if(arrayUniv[i] > max) max = arrayUniv[i];
        }

        return max;
    }

    //6. Ստեղծել  ֆունկցիա, որը ստուգում է թե արդյոք տրված զանգվածը պալինդրոմ է 

    public boolean palindrom(){

        for(int i = 0; i < size / 2; i++){
            if(arrayUniv[i] != arrayUniv[size - 1 - i]) return false;
        }
        return true;

    }

    //7. Ստեղծել bubleSort և selectionSort, mergeSort ֆունկցիաները,որոնք կսորտավորեն զանգվածը։

    public void swap(int i, int j){
        
        int temp = arrayUniv[i];
        arrayUniv[i] = arrayUniv[j];
        arrayUniv[j] = temp;
       
    }

    //bubble 

    public void bubbleSort(){

        boolean swapped;

        for(int i = 0; i < size - 1; ++i){
            swapped = false;
            for(int j = 0; j < size - 1 - i; ++j){
                if(arrayUniv[j] > arrayUniv[j + 1]) {
                    swap(j, j + 1);
                    swapped = true;
                }
            }

            if(swapped == false) break;
        }
    }

    //selection

    public void selectionSort(){
        for(int i = 0; i < size; ++i){

            int minIndex = i;

            for(int j = i + 1; j < size; ++j){
                if(arrayUniv[minIndex] > arrayUniv[j]) minIndex = j;
            }

            swap(i, minIndex);
        }
    }

    //merge

    //[a, ...., b] [b + 1, ...., c]
    public void merge(int a, int b, int c){

        int x = b - a + 1;
        int y = c - b;

        int []X = new int[x];
        int []Y = new int[y];

        for(int i = 0; i < x; ++i) X[i] = arrayUniv[i + a];
        for(int i = 0; i < y; ++i) Y[i] = arrayUniv[i + b + 1];

        int i = 0;
        int j = 0;

        int k = a;
        while (i < x && j < y) {
            if (X[i] <= Y[j]) {
                arrayUniv[k] = X[i];
                i++;
            }
            else {
                arrayUniv[k] = Y[j];
                j++;
            }
            k++;
        }

        while (i < x) {
            arrayUniv[k] = X[i];
            i++;
            k++;
        }

        while (j < y) {
            arrayUniv[k] = Y[j];
            j++;
            k++;
        }

    }

    public void mergeSort(int a, int c){

        if (a >= c) return; 

        int m = a + (c - a) / 2;

        mergeSort(a, m);
        mergeSort(m + 1, c);

        merge(a, m, c);

    }

    //8.Ստեղծել ֆունկցիա, որը ստուգում է թե արդյոք տրված էլեմենտը պատկանում է զանգվածին։

    public boolean binarySearch(int x){

        boolean found = false;

        int left = 0;
        int right = size - 1;

        while(left <= right){
            int mid = (right + left) / 2;
            if(arrayUniv[mid] == x) return true;
            if(arrayUniv[mid] > x) right = mid - 1;
            if(arrayUniv[mid] < x) left = mid + 1;
        }

        return false;
    }

    //9.Գրել ֆունկցիա, որը կվերադարձնի զանգվածում ամենահաճախ հանդիպող էլեմենտը։

    public int mostFrequentElement(){

        int max = 1;
        int index = 0;

        for(int i = 0; i < size; ++i){
            int c = 1;
            for(int j = i + 1; j < size; ++j){
                if(arrayUniv[i] == arrayUniv[j]) c++;
            }

            if(max < c) {
                max = c;
                index = i;
            }
        }

        if(max == 1) return -1;
        return arrayUniv[index];
    }

    //10. Ստեղծել addElement, deleteElement ֆունկցիաները, որոնցից առաջինը պետք է ավելացնի էլեմենտ․ եթե զանգվածը լցված է, 
    //ապա նրա չափը պետք է կրկնապատկել և նոր ավելացնել։ իսկ երկրորդ ֆունկցիան հեռացնում է էլեմենտը։
    //Էլեմենտներն ավելացվում և հեռացվում են զանգվածի վերջից։

    public UniversalArray addElement(int x){

        int []temp = arrayUniv;

        if(count == arrayUniv.length) {
            this.arrayUniv = new int[arrayUniv.length * 2];

            for(int i = 0; i < count; ++i){
            this.arrayUniv[i] = temp[i];
            }

            this.arrayUniv[count] = x;
            count++;
        }

        else {
            this.arrayUniv[count] = x;
            count++;
        }

        return this;
    }

    public UniversalArray deleteElement(){

        int []temp = arrayUniv;
        this.arrayUniv = new int[arrayUniv.length - 1];

        for(int i = 0; i < count - 1; ++i){
            this.arrayUniv[i] = temp[i];
        }

        count --;

        return this;

    }

    //12

    public static int maxOfArrays(UniversalArray[] list){

         int max = list[0].max();

        for(int i = 0; i < list.length; ++i){
            if(max < list[i].max()) max = list[i].max();
        }

        return max;
    }

    public static void initArrayList(UniversalArray []list){

        for(int i = 0; i < list.length; ++i){
            list[i] = new UniversalArray(3);
            list[i].initArray();
        }

    }

    public static void printArrayList(UniversalArray []list){

        for(int i = 0; i < list.length; ++i){
            System.out.print(i + ": ");
            list[i].printArray();
            System.out.println();
        }

    }


    public static void main(String[] args){
        Random rand = new Random();

        //4. main() ֆունկցիայում ստեղծել UniversalArray դասի univArray1 օբյեկտ ,որի չափը կլինի 8։
        // Այդ օբյեկտի համար կանչել initArray և printArray ֆունկցիաները։

        int size = 8;

        UniversalArray obj = new UniversalArray(size);

        //11. Սարքել UniversalArray դասից օբյեկտ և վերևի բոլոր ֆունցկիաները կիրառել։



        //3
        obj.initArray();
        obj.printArray();

        System.out.println();


        //5
        System.out.println("Min: " + obj.min());
        System.out.println("Max: " + obj.max());

        //6
        System.out.println("Palindrome: " + obj.palindrom());

        //7
        System.out.print("Bubble: ");
        obj.bubbleSort();
        obj.printArray();

        System.out.println();

        System.out.print("Selection: ");
        obj.selectionSort();
        obj.printArray();

        System.out.println();

        System.out.print("Merge: ");
        obj.mergeSort(0, size - 1);
        obj.printArray();

        //8
        int x = rand.nextInt(21);
        System.out.println();
        System.out.println(x + ": " + obj.binarySearch(x));

        //9
        if(obj.mostFrequentElement() < 0) System.out.println("No repeating elements");
        else System.out.println("Most frequent element: " + obj.mostFrequentElement());

        //10

        obj.deleteElement().printArray();

        System.out.println();
        
        for(int i = 0; i < 7; ++i){
            obj.addElement(rand.nextInt(6, 7 + 1));
        }

        obj.printArray();

        //12. main-ում ստեղծել ArrayList հավաքածու, որի էլեմենտերը կլինեն UniversalArray դասի օբյեկտներ։ 
        //Գրել ծրագիր, որը կվերադարձնի այդ բոլոր զանգվածների ամենամեծ էլեմենտի արժեքը։

        UniversalArray[] arrayList = new UniversalArray[5];

        System.out.println();

        initArrayList(arrayList);

        System.out.println();
        System.out.println("List of arrays ");

        printArrayList(arrayList);

        System.out.println();
        System.out.println("max: " + maxOfArrays(arrayList));
        System.out.println();


    }

}

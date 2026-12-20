/*###############################  LIST  #################################### */


// public class Main {

//     public static void main(String[] args) {

//         // Collection and List -> Interface
//         // ArrayList -> Concrete Class

//         /*************** ArrayList Basics ***************/

//         // ArrayList<Integer> arraylist = new ArrayList<>();

//         // ** add() **
//         // arraylist.add(10);
//         // arraylist.add(20);
//         // arraylist.add(30);
//         // System.out.println(arraylist);

//         // arraylist.add(40);
//         // System.out.println(arraylist);

//         // ** remove() **
//         // arraylist.remove(0);
//         // System.out.println(arraylist);

//         /******************** List ********************/

//         // List<Integer> list = new ArrayList<>();

//         // ** add() **
//         // list.add(10);
//         // list.add(20);
//         // list.add(30);
//         // System.out.println(list);

//         // ** addAll() **
//         // list.addAll(arraylist);
//         // System.out.println(list);

//         // ** size() **
//         // System.out.println(list.size());

//         // ** removeAll() **
//         // list.removeAll(arraylist);
//         // System.out.println(list);

//         // list.removeAll(list);
//         // System.out.println(list);

//         // ** clear() **
//         // list.clear();
//         // System.out.println(list.size());
//         // System.out.println(list);

//         // ** iterator() **
//         // Iterator<Integer> iterator = list.iterator();

//         // ** hasNext() **
//         // while (iterator.hasNext()) {

//         // ** next() **
//         // System.out.println("Element: " + iterator.next());
//         // }

//         // ** get() **
//         // System.out.println(list.get(0));

//         // ** set() **
//         // list.set(0, 90);
//         // System.out.println(list);

//         // ** contains() **
//         // System.out.println(list.contains(20));

//         // ** toArray() **
//         // Object[] arr = list.toArray();

//         // for (Object obj : arr) {
//         // System.out.println(obj);
//         // }

//         /****************** ArrayList ******************/

//         // Reference type and object type are ArrayList
//         // ArrayList<Integer> list = new ArrayList<>();

//         // // ** add() **
//         // list.add(10);
//         // list.add(90);
//         // list.add(30);
//         // System.out.println(list);

//         // ** sort() - Ascending Order **
//         // Collections.sort(list);
//         // System.out.println(list);

//         // ** sort() - Descending Order **
//         // Collections.sort(list, Collections.reverseOrder());
//         // System.out.println(list);

//         // ** clone() **
//         // List<Integer> list2 = (ArrayList<Integer>) list.clone();
//         // System.out.println(list2);

//         // ** ensureCapacity() **
//         // ArrayList<Integer> list3 = new ArrayList<>();
//         // list3.ensureCapacity(100);

//         // ** isEmpty() **
//         // System.out.println(list3.isEmpty());

//         // ** indexOf() **
//         // System.out.println(list.indexOf(90));

//         /****************** LinkedList ******************/

//         // LinkedList<Integer> list = new LinkedList<>();

//         // // ** add() ** // Adds an element to the list.
//         // list.add(10);
//         // list.add(20);
//         // list.add(30);

//         // // ** addFirst() ** // Adds an element at the beginning.
//         // list.addFirst(5);
//         // System.out.println(list);

//         // // ** addLast() ** // Adds an element at the end.
//         // list.addLast(40);
//         // System.out.println(list);

//         // // ** getFirst() ** // Returns the first element.
//         // System.out.println(list.getFirst());

//         // // ** getLast() ** // Returns the last element.
//         // System.out.println(list.getLast());

//         // // ** removeFirst() ** // Removes and returns the first element.
//         // System.out.println(list.removeFirst());

//         // // ** removeLast() ** // Removes and returns the last element.
//         // System.out.println(list.removeLast());

//         // /******* Queue Methods ******/

//         // // ** offer() ** // Adds an element at the end.
//         // list.offer(50);
//         // System.out.println(list);

//         // // ** peek() ** // Returns the first element without removing it.
//         // System.out.println(list.peek());

//         // // ** poll() ** // Removes and returns the first element.
//         // System.out.println(list.poll());

//         // /**************** Stack Methods ****************/

//         // // ** push() ** // Adds an element at the beginning.
//         // list.push(100);
//         // System.out.println(list);

//         // // ** pop() ** // Removes and returns the first element.
//         // System.out.println(list.pop());

//         /****************** Stack ******************/

//         /********** Common List Methods **********/

//         // List<Integer> list = new Stack<>();

//         // // ** add() **
//         // list.add(10);
//         // list.add(20);
//         // list.add(30);
//         // System.out.println(list);

//         // // ** get() **
//         // System.out.println(list.get(0));

//         // // ** set() **
//         // list.set(0, 100);
//         // System.out.println(list);

//         // // ** size() **
//         // System.out.println(list.size());

//         // // ** contains() **
//         // System.out.println(list.contains(20));

//         // // ** indexOf() **
//         // System.out.println(list.indexOf(20));

//         // // ** isEmpty() **
//         // System.out.println(list.isEmpty());

//         // // ** remove() **
//         // list.remove(0);
//         // System.out.println(list);

//         // // ** clear() **
//         // list.clear();
//         // System.out.println(list);

//         // /********** Stack-Specific Methods **********/

//         // Stack<Integer> stack = new Stack<>();

//         // // ** push() **
//         // stack.push(10);
//         // stack.push(20);
//         // stack.push(30);
//         // System.out.println(stack);

//         // // ** pop() **
//         // System.out.println(stack.pop());

//         // // ** peek() **
//         // System.out.println(stack.peek());

//         // // ** search() **
//         // System.out.println(stack.search(10));

//         // // ** empty() **
//         // System.out.println(stack.empty()); // stack is empty.
//         // System.out.println(stack.empty());

//     }
// }


import java.util.*;





class Patient implements Comparable<Patient> {

 private String name;
 private int priority;
 private String condition;
 private String arrivalTime;



 public Patient(String name, int priority, String condition, String arrivalTime) {

  this.name = name;
  this.priority = priority;
  this.condition = condition;
  this.arrivalTime = arrivalTime;

 }

 public int getPriority() {
  return priority;

 }

 public String getName() {
  return name;

 }

 public String getCondition() {
  return condition;

 }

 public String getArrivalTime() {
  return arrivalTime;

 }

 @Override

 public int compareTo(Patient other) {
  if (this.priority != other.priority) {
   return Integer.compare(this.priority, other.priority);

  }

  return this.arrivalTime.compareTo(other.arrivalTime);

 }



 @Override

 public String toString() {
  return "[P" + priority + "] " + name + " - " + condition + " (" + arrivalTime + ")";

 }

}

class ERQueue {

 private PriorityQueue<Patient> queue;


 public ERQueue() {
  queue = new PriorityQueue<>();

 }
 public void arrive(String name, int priority, String condition, String time) {
  Patient patient = new Patient(name, priority, condition, time);
  queue.add(patient);

 }



 public void treatNext() {
  if (queue.isEmpty()) {
   System.out.println(">>> No patients to treat.");
   return;

  }

  Patient next = queue.poll();
  System.out.println("\n>>> Treating patient now...");
  System.out.println("Treated: " + next);

 }


 public void displayQueue() {
  System.out.println("\n=== UPDATED QUEUE ===");
  System.out.println("Patients Waiting: " + queue.size());
  int i = 1;


  List<Patient> list = new ArrayList<>(queue);
  Collections.sort(list);
  for (Patient p : list) {
   System.out.println(i + ". " + p);

   i++;

  }

 }

}



public class triage_system {

 public static void main(String[] args) {

  ERQueue er = new ERQueue();

  er.arrive("Pedro Cruz", 1, "Head injury - NOW UNCONSCIOUS ⚠️", "23:52");
  er.arrive("Carlos Mendoza", 2, "Compound fracture - leg", "23:50");
  er.arrive("Lisa Wang", 2, "Severe asthma attack", "23:56");
  er.arrive("Maria Santos", 3, "Deep laceration on arm", "23:48");
  er.arrive("Ana Lim", 4, "Sprained ankle", "23:49");


  er.displayQueue();
  er.treatNext();
  er.displayQueue();



 }

}
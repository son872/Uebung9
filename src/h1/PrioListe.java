package h1;

import java.util.ArrayList;

public class PrioListe {

 
 public ArrayList<Patient> myList = new ArrayList<>();

 
 public void addPatient(Patient p) {
     if(myList.isEmpty()) {  
         myList.add(p);
     } else {
         for(int i = 0; i < myList.size(); i++) {
            
             if(p.prio < myList.get(i).prio) {
                 myList.add(i, p);
                 return;     
             }
         }
         
         myList.add(p);
     }
 }

 public Patient getNextPatient() {
     return myList.remove(0);    
 }

 public int getPosition(Patient p) {
     if(myList.contains(p)) {
         return myList.indexOf(p);   
     } else {                        
         return -1;                  
     }
 }

}
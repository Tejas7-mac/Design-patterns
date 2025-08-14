package structuralDesignPattern.facade;

public class HardDrive {

    public String read(long lba, int size){
        return  "Data from sector " + lba;
    }

}

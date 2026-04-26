package service;

public class AutoSaveThread extends Thread {

    private ComplaintService service;
    private boolean running = true;

    public AutoSaveThread(ComplaintService service){
        this.service = service;
        setDaemon(true);   // runs in background safely
    }

    public void stopAutoSave(){
        running = false;
    }

    public void run(){

        while(running){

            try {

                Thread.sleep(20000);   // 20 seconds

                FileService.save(
                        service.getAllComplaints()
                );

                // NO printing here

            } catch(InterruptedException e){
                running = false;
            } catch(Exception e){
                // silent handling
            }
        }
    }
}
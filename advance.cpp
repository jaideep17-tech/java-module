#include <iostream>

using namespace std;

class Item{
    private:
            string name;
            int id;
            float price;
    protected:
             int quantity;  
             
    Item(){}
    
    Item(string name,int id,float price,int quantity){
        this->name = name;
        this->id = id;
        this->price = price;
        this->quantity = quantity;
    }

    public:
         void getdisplay(){
            cout<<"Item name : "<<name<<"\n";
            cout<<"Item id : "<<id<<"\n";
            cout<<"Item price : "<<price<<"\n";
            cout<<"Item quantity : "<<quantity<<"\n";
    }

        void gettotal(){
            cout<<"The total of items quantity is :"<<price*quantity<<"\n";
        }
    ~Item (){
        cout<<"Item Destructed\n";
    }    

};
class Electronics : public Item{
        private:
                int warrantyear;
                float powerusage;
        public:
        Electronics(){}
        Electronics(string name,int id,float price,int quantity,int warrantyear,int powerusage) : Item (name,id,price,quantity){
                    this->warrantyear = warrantyear;
                    this->powerusage = powerusage;
        }

        public:
        void getedisp(){
                getdisplay();
                gettotal();
                cout<<"Item Warranty : "<<warrantyear<<"\n";
                cout<<"Item Power Usage : "<<powerusage<<"\n";
        }

    ~Electronics(){
        cout<<"Electronics Destructed\n";
    }
};

class Grocery : public Item{
    private:
            string expirydate;
            float weight;
    public:
    Grocery() {}
    
    Grocery(string name,int id,float price,int quantity,string expirydate,float weight) : Item(name,id,price,quantity){
        this->expirydate = expirydate;
        this->weight = weight;

    }

    public:
            void getgrocerydisp(){
                    getdisplay();
                    gettotal();
                    cout<<"Item Expiry Date: "<<expirydate<<"\n";
                    cout<<"Item Weight : "<<weight<<"\n";
            }
     ~Grocery(){
        cout<<"Grocery Destructed\n";
     }       
};


int main(){
    int n;
    int m;
    cout<<"Enter the no of items for electronics: \n";
    cin>>n;

    Electronics* electronic = new Electronics[n]();

    for (int i = 0; i < n; i++)
    {
        string name;
        int id;
        float price;
        int quantity;
        int warrantyear;
        float powerusage;
        cout<<"Enter the Element at "<<i+1<<" :"<<"\n";
        cin>>name>>id>>price>>quantity>>warrantyear>>powerusage;

        electronic[i] = Electronics(name,id,price,quantity,warrantyear,powerusage);
    }

    cout<<"Enter the items for grocery: \n";
    cin>>m;

    Grocery* grocery=new Grocery[m]();

    for (int i = 0; i < m; i++)
    {
        string name;
        int id;
        float price;
        int quantity;
        string expirydate;
        float weight;
        cout<<"Enter the Element at "<<i+1<<" :"<<"\n";
        cin>>name>>id>>price>>quantity>>expirydate>>weight;

        grocery[i] = Grocery(name,id,price,quantity,expirydate,weight);
    }
    cout<<"                             \n";

    cout<<"Electronic Items : \n";
    for (int i = 0; i < n; i++)
    {
        electronic[i].getedisp();
    }
    
    cout<<"                             \n";
    cout<<"Grocery Items : \n";
    for (int i = 0; i < m; i++)
    {
        grocery[i].getgrocerydisp();
    }
    
    
    
    

}
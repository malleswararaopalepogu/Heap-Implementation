import java.util.*;

public class Main {
    public static void main(String[] args) {
       Minheap heap = new Minheap();

        heap.insert(30);
        heap.insert(-1);
        heap.insert(10);
        heap.insert(20);
        heap.insert(5);
        heap.insert(15);

        heap.print();

        System.out.println("Minimum: " + heap.peek());

        System.out.println("Removed: " + heap.remove());

        heap.print();
      System.out.println("Hello, World!");
    }
}
class Minheap
{
    ArrayList<Integer> heap;
    public Minheap()
    {
        heap=new ArrayList<>();
    }
    public void insert(int x)
    {
      heap.add(x);
      heapifyUP();
    }
    public void heapifyUP()
    {
      int index=size()-1;
      while(index>0)
      {
        int parent=(index-1)/2;
        if(heap.get(index)<heap.get(parent))
        {
          swap(index,parent);
          index=parent;
        }
        else{
          break;
        }
      }
    }
    public int peek()
    {
      if(size()==0)
      {
        throw new RuntimeException("Heap is Empty");
      }
      return heap.get(0);
    }
    public int remove()
    {
      if(isEmpty())
      {
        throw new RuntimeException("Heap is Empty");
      }
      int min=heap.get(0);
      int last=heap.remove(heap.size()-1);
      if(!isEmpty())
      {
        heap.set(0,last);
        heapifyDown();
      }
      return min;
    }
    public void heapifyDown()
    {
      int index=0;
      while(true)
      {
        int smallest=index;
        int left=(2*index+1);
        int right=(2*index+2);
        if(left<size() && heap.get(left)<heap.get(smallest))
        {
          smallest=left;
        }
        if(right<size() && heap.get(right)<heap.get(smallest))
        {
          smallest=right;
        }
        if(smallest==index)
        {
          return;
        }
        swap(index,smallest);
        index=smallest;
      }
    }
    public boolean isEmpty()
    {
      return size()==0;
    }
    public void swap(int i,int j)
    {
      int temp=heap.get(i);
      heap.set(i,heap.get(j));
      heap.set(j,temp);
    }
    public int size()
    {
      return heap.size();
    }
    public void print()
    {
      System.out.println(heap);
    }
}

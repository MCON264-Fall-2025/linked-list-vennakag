package linkedlist;

import org.apache.commons.lang3.NotImplementedException;
import support.CycleInfo;
import support.LLNode;

public class LinkedListCycleAnalyzer<T> {
    public static <T> CycleInfo detectCycleInfo(LLNode<T> head){
        if(head == null){
            return new CycleInfo(-1,0);
        }

        LLNode<T> slow = head;
        LLNode<T> fast = head;

        while(fast != null&&fast.getLink() != null){
            slow = slow.getLink();
            fast = fast.getLink().getLink();

            if(slow == fast){
                LLNode<T> pointer1 = head;
                LLNode<T> pointer2 = slow;
                int entryIndex = 0;
                while(pointer1!=pointer2){
                    pointer1 = pointer1.getLink();
                    pointer2 = pointer2.getLink();
                    entryIndex++;
                }

                int cycleLength = 1;
                LLNode<T> pointer3 = pointer1.getLink();
                while(pointer3!=pointer1){
                    pointer3 = pointer3.getLink();
                    cycleLength++;
                }
                return new CycleInfo(entryIndex,cycleLength);
            }
        }
        return new CycleInfo(-1,0);
    }
}

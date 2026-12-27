package sort;

public class quicksort {
	
		public static void q_sort(int numbers[],int left, int right) {
			int pivot, l_hold, r_hold;
			l_hold = left;
			r_hold = right;
			pivot = numbers[left];
			while(left < right) {
				while((numbers[right] >= pivot) && (left < right)) {
					right--;
				}
				if(left != right) {
					numbers[left] = numbers[right];
					left++;
				}
				while((numbers[left] <= pivot) && (left < right)) {
					left++;
				}
				if(left != right) {
					numbers[right] = numbers[left];
					right--;
				}
			}
			numbers[left] = pivot;
			if(l_hold < left) {
				q_sort(numbers, l_hold, left - 1);
			}
			if(right < r_hold) {
				q_sort(numbers, left + 1, r_hold);
			}
		}
	}


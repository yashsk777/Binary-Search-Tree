import java.util.Stack; 
5	import java.util.LinkedList;  //only use this if you assign to a Queue variable 
6	import java.util.Queue; 
7	 
8	/** 
9	 * A simple generic Binary Search Tree (BST) implementation 
10	 * that supports basic insertion, traversal operations, etc. 
11	 * This version models a Set: nodes store keys only. 
12	 * 
13	 * @param <K> the key type, which must be Comparable 
14	 */ 
15	public class BinarySearchTree<K extends Comparable<K>> { 
16	     
17	    /** 
18	     * Inner class representing a node in the BST. 
19	     */ 
20	    private class Node { 
21	        private K key; 
22	        private Node left, right; 
23	 
24	        private Node(K key) { 
25	            this.key = key; 
26	        } 
27	    } 
28	 
29	    private Node root; 
30	 
31	    public BinarySearchTree() { 
32	        root = null; 
33	    } 
34	     
35	    public boolean add(K key) { 
36	        if (key == null) { 
37	                throw new NullPointerException("Null values cannot be added"); 
38	        } 
39	        if (root == null) { 
40	            root = new Node(key); 
41	            return true; 
42	        } 
43	        return add(root, key); 
44	    } 
45	    //Recursive helper method to add to the tree, checks by comparing the element to current node 
46	    private boolean add(Node node, K key) { 
47	        if (key.compareTo(node.key) < 0) { 
48	            if (node.left == null) { 
49	                node.left = new Node(key); 
50	                return true; 
51	            } 
52	            return add(node.left, key); 
53	        } else if (key.compareTo(node.key) > 0) { 
54	            if (node.right == null) { 
55	                node.right = new Node(key); 
56	                return true; 
57	            } 
58	            return add(node.right, key); 
59	        } 
60	        return false; 
61	    } 
62	    //Returns a formatted string of the tree with Breadth-First traversal 
63	    public String toString() { 
64	        if (root == null) { 
65	            return "Empty Tree"; 
66	        } 
67	 
68	        Queue<Node> queue = new LinkedList<>(); 
69	        StringBuilder tree = new StringBuilder(); 
70	        queue.offer(root); 
71	        int currLevel = 0; 
72	 
73	        while (!queue.isEmpty()) { 
74	            int levelSize = queue.size(); 
75	            tree.append("Level ").append(currLevel).append("   "); 
76	            for (int i = 0; i < levelSize; i++) { 
77	                Node current = queue.poll(); 
78	                if (current == null) { 
79	                        tree.append("null "); 
80	                    queue.offer(null); 
81	                    queue.offer(null); 
82	                } else { 
83	                        tree.append(current.key).append(" "); 
84	                    queue.offer(current.left); 
85	                    queue.offer(current.right); 
86	                } 
87	            } 
88	            tree.append("\n"); 
89	            //Checks if the current queue only has null values, to see whether there are any more nodes left to add to the StringBuilder 
90	            int nullCounter = 0; 
91	            for (Node currNode : queue) { 
92	                if (currNode == null) { 
93	                        nullCounter++; 
94	                } 
95	            } 
96	            if (nullCounter == queue.size()) { 
97	                break; 
98	            } 
99	            currLevel++; 
100	        } 
101	 
102	        return tree.toString(); 
103	    } 
104	     
105	    public String inOrder() { 
106	        if (root == null) { 
107	                return ""; 
108	        } 
109	        StringBuilder inOrderTree = new StringBuilder(); 
110	        inOrder(root, inOrderTree); 
111	        return inOrderTree.toString().trim(); 
112	    } 
113	    //Private recursive helper method that returns a string from left to root to right 
114	    private void inOrder(Node curr, StringBuilder inOrderTree) { 
115	        if (curr == null) { 
116	                return; 
117	        } 
118	        inOrder(curr.left, inOrderTree); 
119	        inOrderTree.append(curr.key).append(" "); 
120	        inOrder(curr.right, inOrderTree); 
121	    } 
122	    //Uses a stack to return a string from left to root to right 
123	    public String inorderNonRecursive() { 
124	        if (root == null) { 
125	                return ""; 
126	        } 
127	        Stack<Node> stack = new Stack<>(); 
128	        StringBuilder inOrderTree = new StringBuilder(); 
129	        Node curr = root; 
130	        while (curr != null || !stack.isEmpty()) { 
131	            while (curr != null) { 
132	                stack.push(curr); 
133	                curr = curr.left; 
134	            } 
135	            curr = stack.pop(); 
136	            inOrderTree.append(curr.key).append(" "); 
137	            curr = curr.right; 
138	        } 
139	        return inOrderTree.toString().trim(); 
140	    } 
141	     
142	    public String preOrder() { 
143	        if (root == null) { 
144	                return ""; 
145	        } 
146	        StringBuilder preOrderTree = new StringBuilder(); 
147	        preOrder(root, preOrderTree); 
148	        return preOrderTree.toString().trim(); 
149	    } 
150	  //Private recursive helper method that returns a string from root to left to right 
151	    private void preOrder(Node curr, StringBuilder preOrderTree) { 
152	        if (curr == null) { 
153	                return; 
154	        } 
155	        preOrderTree.append(curr.key).append(" "); 
156	        preOrder(curr.left, preOrderTree); 
157	        preOrder(curr.right, preOrderTree); 
158	    } 
159	    //Uses a stack to return a string from root to left to right 
160	    public String preorderNonRecursive() { 
161	        if (root == null) { 
162	                return ""; 
163	        } 
164	        Stack<Node> stack = new Stack<>(); 
165	        StringBuilder preOrderTree = new StringBuilder(); 
166	        stack.push(root); 
167	        while (!stack.isEmpty()) { 
168	            Node curr = stack.pop(); 
169	            preOrderTree.append(curr.key).append(" "); 
170	            if (curr.right != null) { 
171	                stack.push(curr.right); 
172	            } 
173	            if (curr.left != null) { 
174	                stack.push(curr.left); 
175	            } 
176	        } 
177	        return preOrderTree.toString().trim(); 
178	    } 
179	     
180	    public String postOrder() { 
181	        if (root == null) { 
182	                return ""; 
183	        } 
184	        StringBuilder postOrderTree = new StringBuilder(); 
185	        postOrder(root, postOrderTree); 
186	        return postOrderTree.toString().trim(); 
187	    } 
188	  //Private recursive helper method that returns a string from left to right to root 
189	    private void postOrder(Node curr, StringBuilder postOrderTree) { 
190	        if (curr == null) { 
191	                return; 
192	        } 
193	        postOrder(curr.left, postOrderTree); 
194	        postOrder(curr.right, postOrderTree); 
195	        postOrderTree.append(curr.key).append(" "); 
196	    } 
197	  //Uses a stack to return a string from left to right to root 
198	    public String postorderNonRecursive() { 
199	        if (root == null) { 
200	                return ""; 
201	        } 
202	        Stack<Node> stack1 = new Stack<>(); 
203	        Stack<Node> stack2 = new Stack<>(); 
204	        StringBuilder postOrderTree = new StringBuilder(); 
205	        stack1.push(root); 
206	        while (!stack1.isEmpty()) { 
207	            Node curr = stack1.pop(); 
208	            stack2.push(curr); 
209	            if (curr.left != null) { 
210	                stack1.push(curr.left); 
211	            } 
212	            if (curr.right != null) { 
213	                stack1.push(curr.right); 
214	            } 
215	        } 
216	        while (!stack2.isEmpty()) { 
217	                postOrderTree.append(stack2.pop().key).append(" "); 
218	        } 
219	        return postOrderTree.toString().trim(); 
220	    } 
221	     
222	    public K min() { 
223	        if (root == null) { 
224	                return null; 
225	        } 
226	        Node curr = root; 
227	        while (curr.left != null) { 
228	                curr = curr.left; 
229	        } 
230	        return curr.key; 
231	    } 
232	     
233	    public K max() { 
234	        if (root == null) { 
235	                return null; 
236	        } 
237	        Node curr = root; 
238	        while (curr.right != null) { 
239	                curr = curr.right; 
240	        } 
241	        return curr.key; 
242	    } 
243	     
244	    public boolean remove(K key, boolean preferLeft) { 
245	        if (key == null) { 
246	                throw new NullPointerException("Key is null"); 
247	        } 
248	        if (!contains(key)) { 
249	                return false; 
250	        } 
251	        root = remove(root, key, preferLeft); 
252	        return true; 
253	    } 
254	  //Private recursive helper method to remove a node and restructure the tree using post-order conversion 
255	    private Node remove(Node node, K key, boolean preferLeft) { 
256	        if (node == null) { 
257	                return null; 
258	        } 
259	        if (key.compareTo(node.key) < 0) { 
260	                node.left = remove(node.left, key, preferLeft); 
261	        } else if (key.compareTo(node.key) > 0) { 
262	                node.right = remove(node.right, key, preferLeft); 
263	        } else { 
264	            if (node.left == null) { 
265	                return node.right; 
266	            } 
267	            if (node.right == null) { 
268	                return node.left; 
269	            } 
270	            if (preferLeft) { 
271	                Node previous = subtreeMax(node.left); 
272	                node.key = previous.key; 
273	                node.left = remove(node.left, node.key, preferLeft); 
274	            } else { 
275	                Node next = subtreeMin(node.right); 
276	                node.key = next.key; 
277	                node.right = remove(node.right, node.key, preferLeft); 
278	            } 
279	        } 
280	        return node; 
281	    } 
282	 
283	    private boolean contains(K key) { 
284	        return contains(root, key); 
285	    } 
286	    //Helper method to see if the requested node actually exists in the tree 
287	    private boolean contains(Node node, K key) { 
288	        if (node == null) { 
289	                return false; 
290	        } 
291	        if (key.compareTo(node.key) < 0) { 
292	                return contains(node.left, key); 
293	        } else if (key.compareTo(node.key) > 0) { 
294	                return contains(node.right, key); 
295	        } else { 
296	                return true; 
297	        } 
298	    } 
299	    //Finds the min in the current subtree 
300	    private Node subtreeMin(Node node) { 
301	        while (node.left != null) { 
302	                node = node.left; 
303	        } 
304	        return node; 
305	    } 
306	    //Finds the max in the current subtree 
307	    private Node subtreeMax(Node node) { 
308	        while (node.right != null) { 
309	                node = node.right; 
310	        } 
311	        return node; 
312	    } 
313	     
314	    public boolean isPerfect() { 
315	        int depth = getDepth(root); 
316	        return isPerfect(root, depth, 0); 
317	    } 
318	    //Recursive helper method to see if the tree is a perfect tree 
319	    private boolean isPerfect(Node node, int depth, int level) { 
320	        if (node == null) { 
321	                return true; 
322	        } 
323	        if (node.left == null && node.right == null) { 
324	                return depth == level + 1; 
325	        } 
326	        if (node.left == null || node.right == null) { 
327	                return false; 
328	        } 
329	        return isPerfect(node.left, depth, level + 1) && isPerfect(node.right, depth, level + 1); 
330	    } 
331	    //Returns the depth of the tree 
332	    private int getDepth(Node node) { 
333	        int depth = 0; 
334	        while (node != null) { 
335	            depth++; 
336	            node = node.left; 
337	        } 
338	        return depth; 
339	    } 
340	    //Iterative method to see if the tree is a complete tree 
341	    public boolean isComplete() { 
342	        if (root == null) { 
343	                return true; 
344	        } 
345	        boolean nullExists = false; 
346	        Queue<Node> queue = new LinkedList<>(); 
347	        queue.offer(root); 
348	        while (!queue.isEmpty()) { 
349	            Node curr = queue.poll(); 
350	            if (curr == null) { 
351	                nullExists = true; 
352	            } else { 
353	                if (nullExists) { 
354	                        return false; 
355	                } 
356	                queue.offer(curr.left); 
357	                queue.offer(curr.right); 
358	            } 
359	        } 
360	 
361	        return true; 
362	    } 
363	     
364	    public boolean isFull() { 
365	        return isFull(root); 
366	    } 
367	    //Recursive method to see if the tree is a full tree 
368	    private boolean isFull(Node node) { 
369	        if (node == null) { 
370	                return true; 
371	        } 
372	        if (node.left == null && node.right == null) { 
373	                return true; 
374	        } 
375	        if (node.left != null && node.right != null) { 
376	            return isFull(node.left) && isFull(node.right); 
377	        } 
378	        return false; 
379	    } 
380	 
381	} 

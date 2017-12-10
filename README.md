# Design Browser History in Java

Track a single tab with an array list, a current index, and the last reachable index. Back and forward move the current index directly, stopping at the homepage or the last reachable page. Zero steps keeps the current page. Negative steps throw IllegalArgumentException.

Visiting a URL writes it immediately after the current page and sets the last reachable index to that slot. For example, visit home → docs → examples, go back to docs, then visit reference. A forward request now stays at reference because the old examples branch is no longer reachable.

## Big O complexity

| Operation | Time |
| --- | --- |
| Construct with a homepage | O(1) |
| visit | O(1) amortized, O(m) worst case when the backing array grows |
| back or forward | O(1) worst case for any step count |

Storage is O(m) URL references, where m is the maximum number of slots used at once. Entries beyond the last reachable index may retain old URLs until overwritten. This lets a visit discard forward navigation in constant time even after going back many pages.

## Run

```sh
javac BrowserHistory.java
java BrowserHistory
```

Expected output

```text
docs
reference
home
```

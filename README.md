# Kalburgi_Madlibs: Word Substitution Generator

## Program Goal

This Java program functions as a **Mad Libs generator**. It fulfills the assignment objective by demonstrating core programming skills:
1.  **User Interaction:** Prompting a user for various word types (nouns, adjectives, etc.).
2.  **String Manipulation:** Dynamically substituting those words into a predefined story template.

The program successfully handles **9 word substitutions** in a single pass. 
(However it can handle as many as the user requires)

---

## Code Logic and Approach

The program's core functionality is built around a **string iteration**  that finds placeholder text (like [object]) and replaces it with user input using Java's built-in `String` methods.

### 1. The Iteration Loop

The logic resides in a `while` loop that continues as long as it finds an opening square bracket (`[`), ensuring every word slot is filled.

**Code Snippet:**

```java
int startBracket;
// Loop while the opening bracket is found
while ((startBracket = storyTemplate.indexOf("[")) != -1) {
    int endBracket = storyTemplate.indexOf("]", startBracket);
    // ... logic here ...
}
```
## Example of code running

**Example one**

![Alt text](https://github.com/MasterY0das/Madlibs/blob/dd65928b6e7b348b1e0d34ab0a529a2533928563/Screenshot%202025-10-10%20113503.png)

**Example two**
![Alt text](https://github.com/MasterY0das/Madlibs/blob/32ab18eb8af929161f5a96b4b362f88f62497c9a/Screenshot%202025-10-10%20135408.png)

**Example three**

![Alt test](https://github.com/MasterY0das/Madlibs/blob/907839885d5fadc2d2dab46151466b2a9fe59e62/Screenshot%202025-10-10%20135654.png)

## Important syntax

To make your own MadLib enter brackets around the word to specify for the iteration.

**For Example**

``` story Template = "They [verb] and they [verb] with a [noun] ```




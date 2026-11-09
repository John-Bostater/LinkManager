# **LinkManager**
**[Windows OS only]** <br> <br>
This Application will allow a user to manage website & local app link(s) by saving them to 'LinkFolders' where they can be quickly opened via shortcuts on the user's Desktop.
(Any Weblinks opened will use the user's default browser set through Windows)

<br>

## **Features**

The Desktop application will allow users to:

- Create, Remove, & Manage **LinkFolders**

- Add Links to a **LinkFolder**

- Remove Links from a **LinkFolder**

- Save a **LinkFolder** as a Shortcut to the User's Desktop allowing them to open every link contained within it.
	The Desktop Shortcut will respect the Day(s) of the week each link is set to open on.

- Runs Completely **Locally** no connected services & therefore no network usage.

- Keyboard Shortcuts: &nbsp; [Keybinds.md](Keybinds.md)

<br>



## **What LinkFolder works with**

- Web links:  http(s)

- Shortcuts:  .lnk

- Executables:  .exe

- Batch Scripts:  .bat

- & more!

<br>



## **How to Uninstall the Application**

### **After Installing Release.zip & Extracting**
Save **Uninstall.bat** somewhere before you delete the holding Directory(s) of the program [Release] & [Release.zip] <br>
This will Automatically uninstall the LinkFolder program & have the batch script delete itself at the same time (zero-trace)

<br>



## **Why I created this Application**
I created this program as I like being able to click upon a single item on my Desktop that performs multiple actions.
Instead of having to manually open up my programs for the day (vs code, chrome, etc.) I instead was using batch scripts for doing such.
I didn't like having to manage the batch scripts & their links via a text editor, so I instead had the idea of creating this Application for doing such. <br>
Having a GUI for saving links to Folders & being able to execute them & the day(s) of week they execute is useful for my everyday uses of new workflows, picking up where I left off, etc.

<br>


## **Known Issues**

### Dynamic Window Adjustment of UI Elements is not yet functional
Windows are set to a predetermined size:  (1024x768)
This is something I have yet to implement, yet the default size of the program fits most screens well.


## **Coming Soon**

- Progrm will connect with a chrome extension with a button to quicly save links and add them to the user's application/link folders Locally

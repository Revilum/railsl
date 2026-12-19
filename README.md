# RailSL
RailSynchronousLanguage is a DSL which can be used to program the model railway of the Kiel University computer science insitute.

## Dependencies
These tools are needed in order to compile a RailSL Program:
`sudo apt install mvn openjdk-21-jre openjdk-21-jdk`

### For developers
I have bad news for you: You need to install eclipse in order to develop RailSl. Follow this guide: https://github.com/kieler/semantics/wiki/Developer-Eclipse-Setup-with-Oomph to set up `semantics` in eclipse.
After that, select `File -> Import -> Git -> Projects from Git (with smart Import) -> Clone URI`
Paste into the URI a git remote URI of this repo or your personal fork. Click `Next` 2 times. IMPORTANT: The parent folder of the your local semantics repository MUST be the same as the parent folder where you will store the RailSL repository locally. Example `git/semantics` and `git/railsl`. Click on `Clone Submodules` Then finish the import.

## RailwayRCA
RailwayRCA is a customized eclipse version that runs railSL.
To launch RailSL click on: `Run -> Run Configurations -> Eclipse Application -> New`. Change `Run a product` to: `de.cau.cs.kieler.railsl.product.product`. Click on Plug-ins and make sure `Launch with: All workspace and enabled target plug-ins` is selected. Choose a name for the cofiguration of your preference and then run the configuration.
If you are from the future and your job is to convert this into a vscode extension: Thank you! Eclipse is terrible!

## Changing Syntax
When you edit the `plugins/de.cau.cs.kieler.railsl/src/de/cau/cs/kieler/railsl/RailSL.xtext` then you need to run `plugins/de.cau.cs.kieler.railsl/src/de/cau/cs/kieler/railsl/GenerateRailSL.mwe2` which will autogenerate the java files for the parser.

## other stuff
You can find the original thesis where railSL was developed [here](https://rtsys.informatik.uni-kiel.de/~biblio/downloads/theses/dalu-bt.pdf). Take everything you read in there with a large grain of salt because I have changed at least something in every component of this language. If you want to understand the syntax I recommend you look at the `plugins/de.cau.cs.kieler.railsl/src/de/cau/cs/kieler/railsl/RailSL.xtext` file. There is no thesis about RailSL 2.0 because I am doing this as a master project not thesis. I will try to document everything important here. 

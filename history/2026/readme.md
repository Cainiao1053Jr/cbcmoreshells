在该目录下与人类进行对话的agent：
该文件夹用来保存每一轮的对话记录
结构如下：
prompt.txt: 人类这一轮的回答
answers/: 你的回答放这里
prompts/: 当你准备回答时，如果prompts/下最新的txt没有记录prompt.txt的内容，请你复制prompt.txt到此文件夹并改名

answers/下的回答按照answer-<编号>-yyyy-mm-dd-hh-mm.txt命名
prompts/下改名的人类prompt按照prompt-<编号>-yyyy-mm-dd-hh-mm.txt命名
reminder.txt: 备忘录，如果人类说了一些功能以后做，并且在实际执行的时候并未做出而是留到以后，则在这个文件里添加一行概括之后要做的内容
如果需要写test，在src/test/路径下写

不需要使用git commit

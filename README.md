# Resposta da questão 01
Uma Activity é uma classe java cujo ciclo de vida afeta a memória e desempenho, principalmente em rotações, já que o sistema destrói e recria a activity para aplicar as mudanças de configuração. 
Para evitar perda de dados usa-se onSaveInstanceState,chamado antes da activity ser destruída salvando informações temporárias e onRestoreInstanceState,chamado quando a activity é recriada recuperando os dados salvos anteriormente, permitindo que o usuário continue de onde parou.
Esse mecanismo faz parte do conceito de State Restoration, garantindo que o usuário continue de onde parou sem perder infromações mesmo quando o sistema precisa fazer mudanças ou quando algo inesperado acontece.

# Resposta da questão 02
Manifest: Arquivo central de configuração. Nele é declarado as activies, permissões, serviços entre outros, além de definir a activity inicial do programa;
res: Pasta de recursos de interface, contém os layouts, estilos, cores, etc;
R: Classe gerada pelo android, faz o mapeamento dos recursos da pasta res para IDs, permitindo acessar os elementos gráficos.
Activities: Classes java utilizada para representar interface ao usuário e responder à suas interações.
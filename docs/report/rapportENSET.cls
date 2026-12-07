\NeedsTeXFormat{LaTeX2e}
\ProvidesClass{rapportENSET}[2026/09/23 ENSET practical report template]
\LoadClass[a4paper,11pt]{report}

\RequirePackage{fontspec}
\setmainfont{Latin Modern Roman}
\setsansfont{Latin Modern Sans}
\setmonofont{Latin Modern Mono}
\renewcommand{\contentsname}{Table des matières}
\renewcommand{\listfigurename}{Liste des figures}
\renewcommand{\figurename}{Figure}
\renewcommand{\tablename}{Tableau}

\RequirePackage[left=2.35cm,right=2.35cm,top=2.2cm,bottom=2.7cm]{geometry}
\RequirePackage{graphicx}
\RequirePackage{float}
\RequirePackage{caption}
\RequirePackage{subcaption}
\RequirePackage{booktabs}
\RequirePackage{tabularx}
\RequirePackage{array}
\RequirePackage{enumitem}
\RequirePackage{xcolor}
\RequirePackage{microtype}
\RequirePackage{setspace}
\RequirePackage{fancyhdr}
\RequirePackage{titlesec}
\RequirePackage{wallpaper}
\RequirePackage[hidelinks]{hyperref}
\RequirePackage{listings}
\RequirePackage[most]{tcolorbox}

\definecolor{ensetblue}{HTML}{123B63}
\definecolor{codebg}{HTML}{F4F6F8}
\definecolor{codeframe}{HTML}{C8D1DA}
\definecolor{notebg}{HTML}{EDF5FB}

\setlength{\parindent}{0pt}
\setlength{\parskip}{0.35em}
\setlength{\emergencystretch}{2em}
\Urlmuskip=0mu plus 1mu
\linespread{1.08}
\setlist{nosep,leftmargin=1.35em}
\captionsetup{font=small,labelfont=bf,justification=centering}

\titleformat{\chapter}[display]
  {\normalfont\huge\bfseries\color{ensetblue}}{}{0pt}{}
\titlespacing*{\chapter}{0pt}{-22pt}{12pt}
\titleformat{\section}
  {\normalfont\Large\bfseries\color{ensetblue}}{\thesection}{0.7em}{}
\titlespacing*{\section}{0pt}{1.0em}{0.35em}
\titleformat{\subsection}
  {\normalfont\large\bfseries}{\thesubsection}{0.65em}{}
\titlespacing*{\subsection}{0pt}{0.75em}{0.25em}

\newcommand{\reportmodule}{Ingénierie des Infrastructures Bigdata et Cloud}
\newcommand{\reportnumber}{TP0}
\newcommand{\reportyear}{2026/2027}
\newcommand{\reportstudent}{Mohammed \textsc{EL HIMAR}}
\newcommand{\reportsupervisor}{Pr. Kamal \textsc{EL GUEMMAT}}
\newcommand{\reporttopic}{Docker : installation, gestion de conteneurs et d'images, Docker Hub, API REST, création d'une image et extension Docker pour VS Code}

\newcommand{\setreportmodule}[1]{\renewcommand{\reportmodule}{#1}}
\newcommand{\setreportnumber}[1]{\renewcommand{\reportnumber}{#1}}
\newcommand{\setreportyear}[1]{\renewcommand{\reportyear}{#1}}
\newcommand{\setreportstudent}[1]{\renewcommand{\reportstudent}{#1}}
\newcommand{\setreportsupervisor}[1]{\renewcommand{\reportsupervisor}{#1}}
\newcommand{\setreporttopic}[1]{\renewcommand{\reporttopic}{#1}}

\newcommand{\setupreportstyle}{
  \setlength{\headheight}{28pt}
  \pagestyle{fancy}
  \fancyhf{}
  \fancyhead[L]{\small\nouppercase{\leftmark}}
  \fancyhead[R]{\small\nouppercase{\rightmark}}
  \fancyfoot[L]{\small Rapport de \reportnumber}
  \fancyfoot[C]{\small\thepage}
  \fancyfoot[R]{\small\reportyear}
  \renewcommand{\headrulewidth}{0.6pt}
  \renewcommand{\footrulewidth}{0.6pt}
}

\newcommand{\makeensettitle}{
  \newgeometry{top=1.15cm,bottom=1.15cm,left=1.8cm,right=1.8cm}
  \begin{titlepage}
  \thispagestyle{empty}
  \noindent
  \begin{minipage}[c]{0.37\textwidth}
    \raggedright\footnotesize
    \mbox{École Normale Supérieure de}\\
    \mbox{l'Enseignement Technique de Mohammedia}\\
    \mbox{Université Hassan II de Casablanca}
  \end{minipage}\hfill
  \begin{minipage}[c]{0.34\textwidth}
    \centering
    \includegraphics[width=\linewidth]{assets/logos/enset.png}
  \end{minipage}\hfill
  \begin{minipage}[c]{0.25\textwidth}
    \raggedleft
    \includegraphics[width=\linewidth]{assets/logos/arabic_header_centered.png}
  \end{minipage}
  \vspace{0.25cm}\hrule\vspace{2.1cm}

  \begin{center}
  {\Large\bfseries Département Mathématique et Informatique\par}
  \vspace{0.25cm}
  {\large Cycle d'ingénieur -- Filière II-BDCC\par}
  \vspace{0.95cm}
  {\Large\bfseries Module : \reportmodule\par}
  \vspace{0.35cm}
  {\Large\bfseries Rapport de \reportnumber\par}
  \vspace{0.7cm}
  \hrule\vspace{0.55cm}
  {\LARGE\bfseries \reporttopic\par}
  \vspace{0.55cm}\hrule
  \end{center}

  \vspace{1.7cm}
  \begin{minipage}[t]{0.52\textwidth}
    {\large\textbf{Réalisé par :}}\\[6pt]
    {\large\reportstudent}
  \end{minipage}\hfill
  \begin{minipage}[t]{0.38\textwidth}
    {\large\textbf{Supervisé par :}}\\[6pt]
    {\large\reportsupervisor}
  \end{minipage}

  \vfill
  \begin{center}{\large Année universitaire \reportyear}\end{center}
  \ThisLRCornerWallPaper{1}{assets/logos/background.png}
  \end{titlepage}
  \restoregeometry
}

\newcommand{\partietp}[2]{
  \clearpage
  \refstepcounter{chapter}
  \chapter*{Partie #1 : #2}
  \addcontentsline{toc}{chapter}{Partie #1 : #2}
  \markboth{Partie #1}{#2}
}

\newcommand{\reportchapter}[1]{
  \clearpage
  \chapter*{#1}
  \addcontentsline{toc}{chapter}{#1}
  \markboth{#1}{}
}

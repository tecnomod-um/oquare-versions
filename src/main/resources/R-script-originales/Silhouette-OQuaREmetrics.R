##########################################################
##########################################################
###     ANALISIS DATOS DE ONTOLOGIAS: OQuaRE METRICS
### JESUALDO & MANUEL QUESADA & JUANAMARI & ASTRID & MANOLO
##########################################################
###     SILHOUETTE WIDTH
##########################################################
### Path for the Laptop TOSHIBA "GI-EMMA"/ PC MANOLO S.05 "DPTOEIO5"
##########################################################
##########################################################
if (Sys.info()["nodename"]=="DPTOEIO5") {
  setwd("D:/Manolo/Investiga/ManuQuesada/Silhouette")} else {
    if (Sys.info()["nodename"]=="GI-EMMA") {
      setwd("C:/Manolo/Investiga/ManuQuesada/Silhouette")}}
rm(list=ls())
##########################################################
##########################################################
### Librerías
library(cluster)            # para cluster y silhouette
#library(ClusterStability)   # analisis de estabilidad de los clusters
#library(clusterCrit)        # para cluster con bootstrap
library(fpc)                # flexible procedures for clustering
##########################################################
##########################################################
###  Requeire fichero .RData  con variable 
###
###     estable 
###
###  de todos los resultados e incluye clusters ordenados 
###  y todas las medidas trasformadas por Lord et al
###     sil, ch, dunn y db   sobre [0,1] 
load("QualityIndices-Clusters-OQuaREmetrics.RData")
###
##########################################################
##########################################################

##########################################################
##########################################################
### PRELIMINARES: Formato de gráficas
ancho=NULL; alto=NULL; ajuste=NULL; figurename=NULL;
escala=NULL; escalax=NULL; escalal=NULL; escalat=NULL; escalap=NULL;
ancho=7 #dimension de gráfica  (pulgadas)
alto=6 # 4 #dimension de gráfica  (pulgadas)
escala=0.6 #reescalamiento de texto
escalax=escala #reescalamiento de ejes
escalal=0.8 #reescalamiento de etiquetas de ejes
ajuste=0.5 #ajuste 0=izq, 0.5=centrado(defecto), 1=derecha
escalat=0.5
escalap=0.4
par(new=FALSE,bg="white",fg="black", cex=1, mex=.6)
par(mar=c(6,2,6,6))   #márgenes alrededor gráfica (pulgadas)
colores=c("red", "green", "yellow", "blue", "magenta")
figurename="Fig_Silhouette_"
##########################################################
##########################################################

##########################################################
##########################################################
###   ANALISIS DE QUALITY/VALIDITY DE LOS CLUSTERS
###     PARA CADA METRICA:
###             QUALITY FOR EACH ONTOLOGY
###             GLOBAL QUALITY FOR EACH OQuaRE METRIC
##########################################################
##########################################################
onto.matrix=NULL;
onto.matrix=matrix(data=NA, nrow=length(datos.bruto[,2]), ncol=(length(names.metr)+1))
onto.matrix[,1]=levels(datos.bruto[,2])
colnames(onto.matrix)=c("Ontologies",paste(names.metr,sep="."))
for (i.metr in 1:length(names.metr)) { # i.metr= nº de metrica 
  datos=NULL; i.datos=NULL; name.file=NULL;
  metric.onto=NULL; metric.name=NULL; part.onto=NULL; sil.w=NULL;
  metric.onto=datos.bruto[,i.metr+2]
  metric.name=names(datos.bruto)[i.metr+2]
  ##
  i.datos=4+14*(i.metr-1)
  if (estable[[i.datos]]$n.k==5 & estable[[i.datos]]$name.metric==metric.name) {
    part.onto=as.numeric(estable[[i.datos]]$kmk.dynamic.bs.or)
    onto.matrix[,(i.metr+1)]=part.onto
    cluster.stats(dist(metric.onto), part.onto, noisecluster=T)
    sil.w=silhouette(part.onto, dist(metric.onto))
    estable[[i.datos]]$kmk.dynamic.bs.or.numeric=part.onto
    estable[[i.datos]]$sil.width=sil.w
    plot(sil.w, col=colores, main=metric.name, border=NULL)
    ##########################################################
    ###  Exportar GRAFICA en PDF
    name.file <- paste(figurename, i.metr,"_k=5_metric", metric.name, sep="")
    pdf(file=paste(name.file,".pdf",sep=""),width=ancho,height=alto)
    plot(sil.w, col=colores, main=metric.name, border=NULL)
    dev.off()
    ##########################################################
    cat(metric.name, " :  ", onto.matrix[,1][which(part.onto==5)], "\n")
  }
}
###  Guarda modificacion incluyendo sil (original)
save.image("Silhouette-OQuaREmetrics.RData")
##########################################################
##########################################################


##########################################################
##########################################################
load("Silhouette-OQuaREmetrics.RData")
directa=NULL; inversa=NULL; onto.matrix.class=NULL;

directa=c("ANOnto", "AROnto", "CROnto", "INROnto", "POnto", "PROnto", "RROnto")

inversa=c("CBOOnto", "CBOOnto2", "DITOnto", "LCOMOnto", "NACOnto", "NOCOnto",
          "NOMOnto", "RFCOnto", "TMOnto", "TMOnto2", "WMCOnto", "WMCOnto2")

cat("Direct metric: ", directa,"\n")
cat("Quality clusters: C1=C.worst, C2=C.poor, C3=C.moderate, C4=C.good, C5=C.best","\n")
cat(" ", "\n")
cat("Reverse metric: ", inversa,"\n")
cat("Quality clusters: C5=C.worst, C4=C.poor, C3=C.moderate, C2=C.good, C1=C.best","\n")
cat(" ", "\n")

##########################################################
##########################################################
###  Ontologies in clusters #5 or #1
###
for (i.metr in 1:length(names.metr)) { # i.metr= nº de metrica 
  nombre=names.metr[i.metr]
  if (any(nombre== directa)) {
    cat("OQuaRE metric: ", nombre," => C.best:  ", onto.matrix[,1][which(onto.matrix[,i.metr+1]==5)], "\n")} else {
      cat("OQuaRE metric: ", nombre," => C.best:  ", onto.matrix[,1][which(onto.matrix[,i.metr+1]==1)], "\n")} 
  cat(" ", "\n")
}
##########################################################
###  Ontologies in clusters #5 & 4 or #1 & 2
###
for (i.metr in 1:length(names.metr)) { # i.metr= nº de metrica 
  nombre=names.metr[i.metr]
  if (any(nombre== directa)) {
    cat("OQuaRE metric: ", nombre," => C.best:  ", onto.matrix[,1][which(onto.matrix[,i.metr+1]==5)], "\n")
    cat("OQuaRE metric: ", nombre," => C.good:  ", onto.matrix[,1][which(onto.matrix[,i.metr+1]==4)], "\n")} else {
      cat("OQuaRE metric: ", nombre," => C.best:  ", onto.matrix[,1][which(onto.matrix[,i.metr+1]==1)], "\n")
      cat("OQuaRE metric: ", nombre," => C.good:  ", onto.matrix[,1][which(onto.matrix[,i.metr+1]==2)], "\n")} 
  cat(" ", "\n")
}
##########################################################
###  Identify ontologies in good or best quality clusters for each metric
###
onto.matrix.class=onto.matrix
for (i.onto in 1:length(onto.matrix.class[,1])) { # i.onto = n. ontology
  onto.name=onto.matrix.class[i.onto,1]
  for (i.metr in 1:length(names.metr)) {
    metric.name=names.metr[i.metr]
    if (any(directa == metric.name)) {
      if (onto.matrix[i.onto,i.metr+1]==5) {
        onto.matrix.class[i.onto,i.metr+1]="**"} else {
          if (onto.matrix[i.onto,i.metr+1]==4) {
            onto.matrix.class[i.onto,i.metr+1]="*"} else {
              onto.matrix.class[i.onto,i.metr+1]=""}}
      } else {
        if (onto.matrix[i.onto,i.metr+1]==1) {
          onto.matrix.class[i.onto,i.metr+1]="**"} else {
            if (onto.matrix[i.onto,i.metr+1]==2) {
              onto.matrix.class[i.onto,i.metr+1]="*"} else {
                onto.matrix.class[i.onto,i.metr+1]=""}}
      }
  }
}
onto.matrix.class2=onto.matrix.class
for (i.onto in 1:length(onto.matrix.class2[,1])) { # i.onto = n. ontology
  onto.name=onto.matrix.class2[i.onto,1]
  for (i.metr in 1:length(names.metr)) {
    metric.name=names.metr[i.metr]
    if (any(directa == metric.name)) {
      if (onto.matrix[i.onto,i.metr+1]==5) {
        onto.matrix.class2[i.onto,i.metr+1]="C.b"} else {
          if (onto.matrix[i.onto,i.metr+1]==4) {
            onto.matrix.class2[i.onto,i.metr+1]="C.g"} else {
              onto.matrix.class2[i.onto,i.metr+1]=""}}
    } else {
      if (onto.matrix[i.onto,i.metr+1]==1) {
        onto.matrix.class2[i.onto,i.metr+1]="C.b"} else {
          if (onto.matrix[i.onto,i.metr+1]==2) {
            onto.matrix.class2[i.onto,i.metr+1]="C.g"} else {
              onto.matrix.class2[i.onto,i.metr+1]=""}}
    }
  }
}

##########################################################
###  Identify ontologies of TOP10 
###  in good or excellent clusters for each metric
###
onto10=NULL; onto10.matrix=NULL;
onto10=c("BFO","CHEBI","DOID","GO","OBI","PATO","PO","PR","XAO","ZFA")
onto10.matrix.class=matrix(data=NA, nrow=length(onto10), ncol=(length(names.metr)+1))
colnames(onto10.matrix.class)=c("Ontologies",paste(names.metr,sep="."))
onto10.matrix.class[,1]=onto10
###
for (i.onto in 1:length(onto.matrix.class[,1])) { # i.onto = n. ontology
  onto.name=onto.matrix.class[i.onto,1]
  if (any(onto10 == onto.name)) {
      onto10.matrix.class[which(onto10==onto.name),]=onto.matrix.class[i.onto,]
    }
  }
onto10.matrix.class2=onto10.matrix.class
###
for (i.onto in 1:length(onto.matrix.class[,1])) { # i.onto = n. ontology
  onto.name=onto.matrix.class[i.onto,1]
  if (any(onto10 == onto.name)) {
    onto10.matrix.class2[which(onto10==onto.name),]=onto.matrix.class2[i.onto,]
  }
}



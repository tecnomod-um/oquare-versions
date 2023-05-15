##########################################################
##########################################################
###     ANALISIS DATOS DE ONTOLOGIAS: OQuaRE METRICS
###   DE JESUALDO & MANUEL QUESADA & JUANAMARI & ASTRID & MANOLO
##########################################################
##########################################################
### Path for the Laptop TOSHIBA "GI-EMMA"/ PC MANOLO S.05 "DPTOEIO5"
##########################################################
### Librerías
library(fpc)  # flexible procedures for clustering
library(grDevices)  # exportar PNG, TIFF, ...

##########################################################
#load("OriginalData-OQuaREMetrics+static+dynamic-clusters.RData")
datos.bruto=NULL; names.metr=NULL; names.index=NULL; k.cl=NULL;
datos.bruto=frame_raw     # datos originales (metricas sobre 119 ontologias)
k.cl=5                    # número de k-clases.clusters = 5 
names.metr=names(datos.bruto)[-c(1,2)]  #nombres de metricas
##########################################################
##########################################################
## SI SE CARGA FICHERO RDATA 
## NO HAY QUE INTRODUCIR LOS DATOS MANUALMENTE 
##  VER ENTRADA DE DATOS MANUAL AL FINAL DEL SCRIPT
##########################################################
##########################################################

##########################################################
##########################################################
##########################################################
###   ANALISIS DE CLUSTERS K MEANS CON BOOTSTRAP
###     PARA CADA METRICA:
###             ESTABILIDAD DE CLASE (CLUSTER)
##########################################################
##########################################################
#   CALCULATE STABILITY INDEX OF CATEGORIES 
#   & GLOBAL STABILITY INDEX OF EACH METRIC 
#   IN THE CLUSTERING BY USING THE JACCARD COEFICIENT, 
#########################################################
##########################################################
semilla=NULL; contador=NULL;
m.jac=NULL; m.stab.global=NULL; bs.values=NULL; todo.estab=NULL;
semilla=15555;                # semilla aleatorizacion para replicar
bs.values=c(50, 100, 500, 1000)  # valores de replicas bootstrap
m.stab.global=matrix(data=NA, nrow=length(names.metr), ncol=length(bs.values))
contador=0
for (i.metr in 1:length(names.metr)) { # i.metr= nº de metrica para cluster 
  estab=NULL; i=NULL;
  m.jac[[i.metr]]=matrix(data=NA, nrow=length(bs.values), ncol=k.cl)
  contador=contador+1
  i=i.metr+2  
  set.seed(semilla)
  estab$n.metric=i.metr  #nº metrica de tabla original = nºcolumna-2
  estab$name.metric=names.metr[i.metr] #nombre de la métrica
  estab$n.k=k.cl        #nº clases del cluster realizado
  estab$name.ontology=datos.bruto$Description #columna con nombres ontologías
  estab$km5.static=frame_static[,i]     #cluster estático inicial (k=5)
  #estab$km5.dynamic=frame_dynamic[,i]   #cluster dinámico inicial (k=5)
  for (bs in bs.values) {
    #cluster dinamico bootstrap (k=5) 
    km5=NULL;
    km5$cluster=clusterboot(datos.bruto[,i], B=bs, bootmethod="boot", clustermethod=kmeansCBI, krange=k.cl, seed=semilla)
    km5$bspart=km5$cluster$partition
    km5$jac=km5$cluster$bootmean
    ### ahora se reordenan clusters 
    km5$centr=by(datos.bruto[,i],km5$bspart,mean)
    #calcula medias para k clusters (centroides)
    km5$jac.or=km5$jac[order(km5$centr)]
    for (km5.i in 1:length(km5$centr)) {
       km5$means[which(km5$bspart==km5.i)]=km5$centr[km5.i]}
    #asigna valor centroide a todo el cluster
    km5$bspart.or=ordered(km5$means,labels=seq(1,length(km5$centr)))
    #cluster dinamico bootstrap para k clases ordenado
    m.jac[[i.metr]][which(bs.values==bs),]=km5$jac.or
    m.stab.global[i.metr,which(bs.values==bs)]=mean(km5$jac.or)
    estab[[which(bs.values==bs)]]=km5
  }
  todo.estab[[contador]]=estab
  save.image("StabilityIndex-Clusters-OQuaREmetrics.RData")
}
rownames(m.stab.global)=names.metr
colnames(m.stab.global)=paste("b=",bs.values,sep="")
save.image("StabilityIndex-Clusters-OQuaREmetrics.RData")
#########################################################
#########################################################

##########################################################
##########################################################
# PRELIMINARES: Datos + Formato de gráficas
##########################################################
#load("StabilityIndex-Clusters-OQuaREmetrics.RData")
##########################################################
ancho=NULL; alto=NULL; ajuste=NULL; 
escala=NULL; escalax=NULL; escalal=NULL; escalat=NULL; escalap=NULL;
ancho=6 #dimension de gráfica  (pulgadas)
alto=4 #dimension de gráfica  (pulgadas)
escala=0.6 #reescalamiento de texto
escalax=escala #reescalamiento de ejes
escalal=0.8 #reescalamiento de etiquetas de ejes
ajuste=0.5 #ajuste 0=izq, 0.5=centrado(defecto), 1=derecha
escalat=0.5
escalap=0.4
##########################################################
colores <- c("black", "blue", "red", "darkgreen", "orange", "magenta", "gray")
ltype <- c(1,         2,      3,      4,         3,         4,      6) 
# 1=solido, 2=rayas, 3=puntos, 4=punto-raya, 5=rayas larga, 6=rayas corta-larga
stype <- c("o", "l")
pchtype <- c(1,  2,  3,  4,  5,  5)
##########################################################
par(new=FALSE,bg="white",fg="black")
par(mar=c(5,5,3,3))            #márgenes alrededor gráfica (pulgadas)
xnames=names.metr
ynames="Global Stability Indices"
plot(m.stab.global[,1], main="", axes=TRUE, col.axis="white",
    xlim=c(1,19), xlab="", ylim=c(0.65,0.87), ylab=ynames, 
    col=colores[1],type="o", lwd=1, lty=ltype[1])
axis(1,at=1:19,labels=xnames,las=2,cex.axis=0.75)
axis(2,las=3,cex.axis=0.75)
labels <- c("b=50","b=100","b=500","b=1000")
legend("bottomright", legend=labels, inset=.01, lwd=1, 
       lty=ltype[1:4], col=colores[1:4], cex=0.7, pch=pchtype[1:4])
#axis(1,at=manuel$Individuo,labels=manuel$Metricas,cex=las=2,line=3);axis(2)
lines(m.stab.global[,2],type="o",lty=ltype[2],col=colores[2],pch=pchtype[2])
lines(m.stab.global[,3],type="o",lty=ltype[3],col=colores[3],pch=pchtype[3])
lines(m.stab.global[,4],type="o",lty=ltype[4],col=colores[4],pch=pchtype[4])
#abline(h=0.75, lty=ltype[3],col=colores[7])
##########################################################
figurename=NULL;
figurename="Fig_GlobalStability"
####################  Exportar GRAFICA en PDF
pdf(file=paste(figurename,".pdf",sep=""),width=ancho,height=alto)
par(new=FALSE,bg="white",fg="black")
par(mar=c(5,5,3,3))            #márgenes alrededor gráfica (pulgadas)
xnames=names.metr
ynames="Global Stability Indices"
plot(m.stab.global[,1], main="", axes=TRUE, col.axis="white",
     xlim=c(1,19), xlab="", ylim=c(0.65,0.87), ylab=ynames, 
     col=colores[1],type="o", lwd=1, lty=ltype[1])
axis(1,at=1:19,labels=xnames,las=2,cex.axis=0.75)
axis(2,las=3,cex.axis=0.75)
labels <- c("b=50","b=100","b=500","b=1000")
legend("bottomright", legend=labels, inset=.01, lwd=1, 
       lty=ltype[1:4], col=colores[1:4], cex=0.7, pch=pchtype[1:4])
#axis(1,at=manuel$Individuo,labels=manuel$Metricas,cex=las=2,line=3);axis(2)
lines(m.stab.global[,2],type="o",lty=ltype[2],col=colores[2],pch=pchtype[2])
lines(m.stab.global[,3],type="o",lty=ltype[3],col=colores[3],pch=pchtype[3])
lines(m.stab.global[,4],type="o",lty=ltype[4],col=colores[4],pch=pchtype[4])
#abline(h=0.75, lty=ltype[3],col=colores[7])
dev.off()
##########################################################
####################  Exportar GRAFICA en EPS
#TODO postscript(file=paste(figurename,".eps",sep=""),width=ancho,height=ancho)
par(new=FALSE,bg="white",fg="black")
par(mar=c(5,5,3,3))            #márgenes alrededor gráfica (pulgadas)
xnames=names.metr
ynames="Global Stability Indices"
plot(m.stab.global[,1], main="", axes=TRUE, col.axis="white",
     xlim=c(1,19), xlab="", ylim=c(0.65,0.87), ylab=ynames, 
     col=colores[1],type="o", lwd=1, lty=ltype[1])
axis(1,at=1:19,labels=xnames,las=2,cex.axis=0.75)
axis(2,las=3,cex.axis=0.75)
labels <- c("b=50","b=100","b=500","b=1000")
legend("bottomright", legend=labels, inset=.01, lwd=1, 
       lty=ltype[1:4], col=colores[1:4], cex=0.7, pch=pchtype[1:4])
#axis(1,at=manuel$Individuo,labels=manuel$Metricas,cex=las=2,line=3);axis(2)
lines(m.stab.global[,2],type="o",lty=ltype[2],col=colores[2],pch=pchtype[2])
lines(m.stab.global[,3],type="o",lty=ltype[3],col=colores[3],pch=pchtype[3])
lines(m.stab.global[,4],type="o",lty=ltype[4],col=colores[4],pch=pchtype[4])
#abline(h=0.75, lty=ltype[3],col=colores[7])
dev.off()
##########################################################
####################  Exportar GRAFICA en TIFF
#TODO tiff(file=paste(figurename,".tif",sep=""),width=ancho,height=ancho,unit="in",res=600)
par(new=FALSE,bg="white",fg="black")
par(mar=c(5,5,3,3))            #márgenes alrededor gráfica (pulgadas)
xnames=names.metr
ynames="Global Stability Indices"
plot(m.stab.global[,1], main="", axes=TRUE, col.axis="white",
     xlim=c(1,19), xlab="", ylim=c(0.65,0.87), ylab=ynames, 
     col=colores[1],type="o", lwd=1, lty=ltype[1])
axis(1,at=1:19,labels=xnames,las=2,cex.axis=0.75)
axis(2,las=3,cex.axis=0.75)
labels <- c("b=50","b=100","b=500","b=1000")
legend("bottomright", legend=labels, inset=.01, lwd=1, 
       lty=ltype[1:4], col=colores[1:4], cex=0.7, pch=pchtype[1:4])
#axis(1,at=manuel$Individuo,labels=manuel$Metricas,cex=las=2,line=3);axis(2)
lines(m.stab.global[,2],type="o",lty=ltype[2],col=colores[2],pch=pchtype[2])
lines(m.stab.global[,3],type="o",lty=ltype[3],col=colores[3],pch=pchtype[3])
lines(m.stab.global[,4],type="o",lty=ltype[4],col=colores[4],pch=pchtype[4])
#abline(h=0.75, lty=ltype[3],col=colores[7])
dev.off()
##########################################################
####################  Exportar GRAFICA en PNG
png(file=paste(figurename,".png",sep=""),width=ancho,height=ancho,unit="in",res=600)
par(new=FALSE,bg="white",fg="black")
par(mar=c(5,5,3,3))            #márgenes alrededor gráfica (pulgadas)
xnames=names.metr
ynames="Global Stability Indices"
plot(m.stab.global[,1], main="", axes=TRUE, col.axis="white",
     xlim=c(1,19), xlab="", ylim=c(0.65,0.87), ylab=ynames, 
     col=colores[1],type="o", lwd=1, lty=ltype[1])
axis(1,at=1:19,labels=xnames,las=2,cex.axis=0.75)
axis(2,las=3,cex.axis=0.75)
labels <- c("b=50","b=100","b=500","b=1000")
legend("bottomright", legend=labels, inset=.01, lwd=1, 
       lty=ltype[1:4], col=colores[1:4], cex=0.7, pch=pchtype[1:4])
#axis(1,at=manuel$Individuo,labels=manuel$Metricas,cex=las=2,line=3);axis(2)
lines(m.stab.global[,2],type="o",lty=ltype[2],col=colores[2],pch=pchtype[2])
lines(m.stab.global[,3],type="o",lty=ltype[3],col=colores[3],pch=pchtype[3])
lines(m.stab.global[,4],type="o",lty=ltype[4],col=colores[4],pch=pchtype[4])
#abline(h=0.75, lty=ltype[3],col=colores[7])
dev.off()
##########################################################
save.image("StabilityIndex-Clusters-OQuaREmetrics.RData")
#########################################################


#########################################################
save.image("StabilityIndex-Clusters-OQuaREmetrics.RData")
#########################################################
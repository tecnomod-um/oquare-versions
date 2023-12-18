##########################################################
##########################################################
###     ANALISIS DATOS DE ONTOLOGIAS: OQuaRE METRICS
###   DE JESUALDO & MANUEL QUESADA & JUANAMARi & ASTRID & MANOLO
##########################################################
##########################################################
### Path for the Laptop TOSHIBA "GI-EMMA"/ PC MANOLO S.05 "DPTOEIO5"
##########################################################
##########################################################
### Librer?as
library(cluster)
library(ClusterStability)  # analisis de estabilidad de los clusters
library(clusterCrit) # para cluster con bootstrap
library(fpc)  # flexible procedures for clustering
library(corrplot) # analisis de las correlaciones y graficas
##########################################################
#load("OntoMetrics+static+dynamic.RData")
datos.bruto=NULL; names.metr=NULL; names.index=NULL; k.min=NULL; k.max=NULL;
datos.bruto=frame_raw     # datos originales (metricas sobre 119 ontologias)
names.metr=names(datos.bruto)[-c(1,2)]  #nombres de metricas
names.index=c("ch","sil","dunn","db")
k.min=2; k.max=15;        # recorrido de n? k clases para cluster
##########################################################
##########################################################
## SI SE CARGA FICHERO RDATA 
## NO HAY QUE INTRODUCIR LOS DATOS MANUALMENTE 
##  VER ENTRADA DE DATOS MANUAL AL FINAL DEL SCRIPT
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
# library(ClusterStability)
##########################################################
#  Cambiar  el valor de   salta="s"  
#  para realizar de nuevo todos los c?lculos
##########################################################
do.clusters=NULL; do.graf.ind=NULL; do.graf.global=NULL; do.graf.metr=NULL;
do.clusters="s"     # n=NO hace calculos estabilidad (coge los guardados)
do.graf.ind="y"     # n=NO hace graficas estabilidad individuales x (m?trica & n?k)
do.graf.global="y"  # n=NO hace graficas estabilidad global x m?trica
do.graf.metr="y"    # n=NO hace graficas estabilidad global x indice
##########################################################

##########################################################
##########################################################
#   CALCULATE QUALITY INDICES OF ONTOLOGIES (SINGLE) 
#   & GLOBAL QUALITY INDICES OF EACH METRIC FOR EACH K NUMBER
#   IN THE CLUSTERING, 
#   ADD INITIAL PATTERN CLUSTERS FOR K=5 (STATIC & DYNAMIC)
#   & BOOTSTRAP CLUSTERING (k=5 & k in 2:15)
#########################################################
##########################################################
if (do.clusters!="n") {         # Recalcula cluster y estabilidad 
  estable=NULL; m.global=NULL; e.global=NULL; i.min=NULL; i.max=NULL;
  contador=NULL; semilla=NULL; 
  semilla=15555;                # semilla aleatorizacion para replicar
  contador=0;                   # inicia contador
  remuestreo=10;
  i.min=1; i.max=k.max-(k.min-1); # recorrido columnas para k del cluster
  for (i.metr in 1:length(names.metr)) { # i.metr= n? de metrica para cluster 
    m.global[[i.metr]]=matrix(data=NA, nrow=i.max, ncol=4)
    for (j.k in i.min:i.max) {  # j.k= n? de clases para cluster 
      e.res=NULL; e.res.or=NULL; i=NULL; j=NULL;
      contador=contador+1    #  n?orden total de resultado
      i=i.metr+2             #  n?columna = i.metr+2
      j=j.k+1                #  n?k clases = j.k+1
      set.seed(semilla)
      e.res=ClusterStability(dat=datos.bruto[,i],k=j, replicate=remuestreo, type='kmeans')
         #por m?trica y n.k: guarda 4 medidas calidad indiv (ontologia) y 4 globales
      e.res$n=contador       #n? orden en total (N? m?tricas x n? k-cluster realizados)
      e.res$n.metric=i.metr  #n? metrica de tabla original = n?columna-2
      e.res$name.metric=names.metr[i.metr] #nombre de la m?trica
      e.res$n.k=j            #n? clases del cluster realizado
      e.res$name.ontology=datos.bruto$Description #columna con nombres ontolog?as
      e.res$km5.static=frame_static[,i] #cluster est?tico inicial (k=5)
      #e.res$km5.dynamic=frame_dynamic[,i] #cluster din?mico inicial (k=5)
      e.res$km5.dynamic.bs=clusterboot(datos.bruto[,i], B=remuestreo, bootmethod="boot",clustermethod=kmeansCBI,krange=5, seed=semilla)$partition
                             #cluster dinamico bootstrap (k=5) 
      e.res$kmk.dynamic.bs=clusterboot(datos.bruto[,i], B=remuestreo, bootmethod="boot",clustermethod=kmeansCBI,krange=j, seed=semilla)$partition
                             #cluster dinamico bootstrap para k clases (k = n.k)
      ### ahora se reordenan clusters 
      e.res.or$centr=by(datos.bruto[,i],e.res$kmk.dynamic.bs,mean)
                             #calcula medias para k clusters (centroides)
      for (e.res.or.i in 1:length(e.res.or$centr)) {
        e.res.or$means[which(e.res$kmk.dynamic.bs==e.res.or.i)]=e.res.or$centr[e.res.or.i]}
                             #asigna valor centroide a todo el cluster
      e.res$kmk.dynamic.bs.or=ordered(e.res.or$means,labels=seq(1,length(e.res.or$centr)))
                             #cluster dinamico bootstrap para k clases ordenado
      ###
      estable[[contador]]=e.res #lista con todos los resultados
      m.global[[i.metr]][j.k,]=c(e.res$ST_global_ch,e.res$ST_global_sil,e.res$ST_global_dunn,e.res$ST_global_db)
      }  # END for j.k 
    }  # END for i.metr 
  for (j.k in i.min:i.max) { # j.k= n? de clases para cluster
    e.global[[j.k]]=matrix(data=NA, nrow=length(names.metr), ncol=4)
    for (i.metr in 1:length(names.metr)) { # i.metr= n? de metrica para cluster 
      e.global[[j.k]][i.metr,]=m.global[[i.metr]][j.k,]
      }
    }
  save.image("QualityIndices-Clusters-OQuaREmetrics.RData")
} # end if do.clusters
##########################################################
##########################################################


##########################################################
##########################################################
# PRELIMINARES: Datos + Formato de gr?ficas
##########################################################
load("QualityIndices-Clusters-OQuaREmetrics.RData")
ancho=NULL; alto=NULL; ajuste=NULL; 
escala=NULL; escalax=NULL; escalal=NULL; escalat=NULL; escalap=NULL;
ancho=6 #dimension de gr?fica  (pulgadas)
alto=4 #dimension de gr?fica  (pulgadas)
escala=0.6 #reescalamiento de texto
escalax=escala #reescalamiento de ejes
escalal=0.8 #reescalamiento de etiquetas de ejes
ajuste=0.5 #ajuste 0=izq, 0.5=centrado(defecto), 1=derecha
escalat=0.5
escalap=0.4
##########################################################

##########################################################
##########################################################
#   GRAFICAS DE CALIDAD DE ONTOLOGIAS (INDIVIDUALES)
#   REORDENADAS PARA CADA NUEMRO K CLASES DEL CLUSTER PATRON 
#    (PARA CADA METRICA 1:19 Y K=2:15 
#     => 19x14:  4 INDICE x 4 CLUSTER PATRON (4x4)   
#      CULSTERES PATRONES STATIC & DYNAMIC (K=5)  
#           Y HACE CLUSTERES BOOTSTRAP (k=5 & k=2:15)
#########################################################
##########################################################

mainDir="/tmp"
subDir="r-tmp"
dir.create(file.path(mainDir, subDir), showWarnings = FALSE)
setwd(file.path(mainDir, subDir))
listaFigurasGrafInd=NULL
contadorFiguras=1

if (do.graf.ind!="n") { #Hacer graficas estabilidad individuales x (m?trica & n?k)
  #   FOR => PARA TODOS LOS CASOS 266  (19 metricas x 14 n.k cluster) 
  for (id.caso in 1:length(estable)) 
    { # identificador de caso para prueba
    caso=NULL; caso.datos=NULL; nombres=NULL; fila=NULL;
    caso=estable[[id.caso]]
    caso.datos=data.frame(caso$ST_ch, caso$ST_sil, caso$ST_dunn, caso$ST_db, caso$km5.static, caso$km5.dynamic, caso$km5.dynamic.bs, caso$kmk.dynamic.bs)
    nombres=names(caso.datos)
    fila=caso$n.k-1 # fila=n? de k clases del cluster
    if (fila==4) {  #fila 4 <=> n.k=5 #solo graficas estabilidad x Cluster en 5 clases    
      id.c=NULL;
      for (id.c in 5:8) { #identificador cluster patron  5:8 
        id.e=NULL;
        for (id.e in 1:4){ #identificador indice estabilidad 1:4
          ########################## START GRAFICA
          x=NULL; y=NULL; x.or=NULL; x.orden=NULL; x.marcas=NULL; 
          x.label=NULL; y.label=NULL; x.name=NULL; y.name=NULL; g.main=NULL; 
          v.line=NULL; l.pos=NULL; separ=NULL; id.estab=NULL; id.cluster=NULL;
          x.or=order(caso.datos[,id.c])  #ordena las clases del cluster
          x=caso.datos[,id.c][x.or]      #redefine el cluster con las clases ordenadas 
          y=caso.datos[,id.e][x.or]      #reordena estabilidad emparejada a las clases
          x.orden=order(x)        #enumeracion de individuos del cluster con clases ordenadas
          x.name=substr(nombres[id.c],start=6,stop=length(strsplit(nombres[id.c],"")[[1]]))
          x.marcas=levels(factor(x))
          x.label=paste("Classes by: ",toupper(x.name),sep="")
          y.name=substr(nombres[id.e],start=9,stop=length(strsplit(nombres[id.e],"")[[1]]))
          y.label=paste("Stability Index: ",toupper(y.name),sep="")
          g.main=paste("Metric: ",caso$name.metric,sep="")
          v.line=by(order(x),x,max)+0.5 #punto medio entre clases del cluster
          l.pos=v.line-diff(c(min(x.orden),v.line))/2  #punto para etiquetas de clases
          ####################    GRAFICA EN VENTANA
          par(new=FALSE,bg="white",fg="black")
          par(mar=c(5,5,3,3))            #m?rgenes alrededor gr?fica (pulgadas)
          plot(x.orden,y,xaxt="n",type="o",xlab="",ylab="",main=g.main)
          mtext(side=1, text=x.label,line=2)
          mtext(side=2, text=y.label,line=2)
          separ=v.line[-length(v.line)]  #solo separaciones internas
          for (vl in separ) {abline(v=vl,lty=3)}
          axis(side=1, at=l.pos, labels=x.marcas, tcl=0, lwd.ticks=0, 
               col="white", col.ticks="white",col.lab="black", mgp=c(0,1,1) ) #eje x
          ##########################################################
          figurename=NULL;
          figurename="Fig_"
          figurename <- paste(figurename,caso$n,"_k=",caso$n.k,"_",caso$n.metric,"=",caso$name.metric,"_",x.name,"_ST=",y.name,sep="")
          ####################  Exportar GRAFICA en PDF
          listaFigurasGrafInd[contadorFiguras]=paste(figurename,".pdf",sep="")
          contadorFiguras=contadorFiguras+1
          
          pdf(file=paste(figurename,".pdf",sep=""),width=ancho,height=alto)
          par(new=FALSE,bg="white",fg="black")
          par(mar=c(5,5,3,3))            #m?rgenes alrededor gr?fica (pulgadas)
          plot(x.orden,y,xaxt="n",type="o",xlab="",ylab="",main=g.main)
          mtext(side=1, text=x.label,line=2)
          mtext(side=2, text=y.label,line=2)
          separ=v.line[-length(v.line)]  #solo separaciones internas
          for (vl in separ) {abline(v=vl,lty=3)}
          axis(side=1, at=l.pos, labels=x.marcas, tcl=0, lwd.ticks=0, 
               col="white", col.ticks="white",col.lab="black", mgp=c(0,1,1)) #eje x
          dev.off()
          ##########################################################
          ####################  Exportar GRAFICA en TIFF
          listaFigurasGrafInd[contadorFiguras]=paste(figurename,".tif",sep="")
          contadorFiguras=contadorFiguras+1
          
          tiff(filename=paste(figurename,".tif",sep=""),width=ancho,height=alto, units="in", res=300)
          par(new=FALSE,bg="white",fg="black")
          par(mar=c(5,5,3,3))            #m?rgenes alrededor gr?fica (pulgadas)
          plot(x.orden,y,xaxt="n",type="o",xlab="",ylab="",main=g.main)
          mtext(side=1, text=x.label,line=2)
          mtext(side=2, text=y.label,line=2)
          separ=v.line[-length(v.line)]  #solo separaciones internas
          for (vl in separ) {abline(v=vl,lty=3)}
          axis(side=1, at=l.pos, labels=x.marcas, tcl=0, lwd.ticks=0, 
               col="white", col.ticks="white",col.lab="black", mgp=c(0,1,1)) #eje x
          dev.off()
          ########################## END GRAFICA
          } # end for id.e
        } # end for id.c  
      } # end if fila=4 (k=5 clases)
    }  #END FOR id.caso
  save.image("QualityIndices-Clusters-OQuaREmetrics.RData")
  }  #END  if do.graf.ind
##########################################################
##########################################################

##########################################################
##########################################################
#   GRAFICAS ESTABILIDAD GLOBAL DE ONTOLOGIAS POR METRICA 
#   RESPECTO AL NUMERO DE CLASES EN EL CLUSTER
##########################################################
########################################################## 

listaFigurasGrafGlobal=NULL
contadorFiguras=1

if (do.graf.global!="n") {    #Hacer gr?ficas estabilidad global
  #Reinicia matrices de estabilidad global para (k,indice)  
  mat.global=NULL; nombres=NULL;
  mat.global=m.global;
  nombres=names.index;
  for (m.g in 1:(length(names.metr))) {  #Para cada metrica 
    #########
    x=NULL; x.label=NULL; x.name=NULL; y.label=NULL; g.main=NULL; leg.g=NULL;
    x=seq(2,15)     # n? de k clases del cluser
    #########
    ymin=NULL; ymax=NULL; xmin=NULL; xmax=NULL; xleg=NULL; yleg=NULL; 
    c.max=NULL; t.linea=NULL; t.color=NULL; ymarcas=NULL;
    xmin=min(x); xmax=max(x); 
    xleg=(xmax-xmin)*escalal;
    c.max=dim(mat.global[[m.g]])[2];
    ymin=min(mat.global[[m.g]]); ymax=1;#max(m.global[[m.g]]);
    ymarcas=round(seq(ymin,ymax,length.out=5),2)
    yleg=ymin+((ymax-ymin)/2)*seq(c.max,1,-1)/(2*c.max)
    t.linea=seq(1,c.max)     #1=solid, 2=dash, 3=dot, 4=dotdash, 5=longdash
    t.color=rep("black",c.max) #c("black","dimgrey","darkgrey","grey","lightgrey")
    #########
    x.label="Number of classes (k)"
    x.name=names.metr[m.g]
    y.label="Global Stability Index" #paste("Global Stability Index: ",toupper(y.name),sep="")
    g.main=paste("Metric: ",x.name,sep="")
    ####################    GRAFICA EN VENTANA
    par(new=FALSE,bg="white",fg="black")
    par(mar=c(5,5,3,3))            #m?rgenes alrededor gr?fica (pulgadas)
    for (m in 1:4){  # m = 1:4 indice de establidad global c(ch, sil, dunn, db) 
      y=NULL;  y.name=NULL; 
      y=mat.global[[m.g]][,m]      #reordena estabilidad emparejada a las clases
      y.name=names.index[m] #substr(nombres[m],start=9,stop=length(strsplit(nombres[m],"")[[1]]))
      leg.g[m] <- paste(y.name," index",sep="")
      plot(x,y, type="l", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, 
           xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      par(new=TRUE)
      plot(x,y, type="o", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, 
           xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      legend(list(x=xleg, y=yleg[m]), legend=leg.g[m], lty=t.linea[m], col=t.color[m],
           pch=NA_integer_, xjust=0, yjust=1, seg.len=3, merge=TRUE, bty="n", cex=escalal)
      par(new=TRUE)
      } #END for  m indice estabilidad global
    mtext(side=1, text=x.label,line=2)
    mtext(side=2, text=y.label,line=2)
    axis(side=1, at=x, labels=x) #eje x
    axis(side=2, at=ymarcas, labels=ymarcas) #eje y
    par(new=FALSE)
    ####################
    figurename=NULL;
    figurename="Fig_STGlobal_"
    figurename <- paste(figurename,"_Metric=",x.name,sep="")
    ####################  Exportar GRAFICA en PDF
    listaFigurasGrafGlobal[contadorFiguras]=paste(figurename,".pdf",sep="")
    contadorFiguras=contadorFiguras+1
    
    pdf(file=paste(figurename,".pdf",sep=""),width=ancho,height=alto)
    par(new=FALSE,bg="white",fg="black")
    par(mar=c(5,5,3,3))            #m?rgenes alrededor gr?fica (pulgadas)
    for (m in 1:4){  # m = 1:4 indice de establidad global c(ch, sil, dunn, db) 
      y=NULL;  y.name=NULL; 
      y=mat.global[[m.g]][,m]      #reordena estabilidad emparejada a las clases
      y.name=names.index[m] #substr(nombres[m],start=9,stop=length(strsplit(nombres[m],"")[[1]]))
      leg.g[m] <- paste(y.name," index",sep="")
      plot(x,y, type="l", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, 
           xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      par(new=TRUE)
      plot(x,y, type="o", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, 
           xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      legend(list(x=xleg, y=yleg[m]), legend=leg.g[m], lty=t.linea[m], col=t.color[m],
             pch=NA_integer_, xjust=0, yjust=1, seg.len=3, merge=TRUE, bty="n", cex=escalal)
      par(new=TRUE)
      } #END for  m indice estabilidad global
    mtext(side=1, text=x.label,line=2)
    mtext(side=2, text=y.label,line=2)
    axis(side=1, at=x, labels=x) #eje x
    axis(side=2, at=ymarcas, labels=ymarcas) #eje y
    par(new=FALSE)
    dev.off()
    ####################  Exportar GRAFICA en TIFF
    listaFigurasGrafGlobal[contadorFiguras]=paste(figurename,".tif",sep="")
    contadorFiguras=contadorFiguras+1
    
    tiff(filename=paste(figurename,".tif",sep=""),width=ancho,height=alto, units="in", res=300)
    par(new=FALSE,bg="white",fg="black")
    par(mar=c(5,5,3,3))            #m?rgenes alrededor gr?fica (pulgadas)
    for (m in 1:4){  # m = 1:4 indice de establidad global c(ch, sil, dunn, db) 
      y=NULL;  y.name=NULL; 
      y=mat.global[[m.g]][,m]      #reordena estabilidad emparejada a las clases
      y.name=names.index[m] #substr(nombres[m],start=9,stop=length(strsplit(nombres[m],"")[[1]]))
      leg.g[m] <- paste(y.name," index",sep="")
      plot(x,y, type="l", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, 
           xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      par(new=TRUE)
      plot(x,y, type="o", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, 
           xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      legend(list(x=xleg, y=yleg[m]), legend=leg.g[m], lty=t.linea[m], col=t.color[m],
             pch=NA_integer_, xjust=0, yjust=1, seg.len=3, merge=TRUE, bty="n", cex=escalal)
      par(new=TRUE)
      } #END for  m indice estabilidad global
    mtext(side=1, text=x.label,line=2)
    mtext(side=2, text=y.label,line=2)
    axis(side=1, at=x, labels=x) #eje x
    axis(side=2, at=ymarcas, labels=ymarcas) #eje y
    par(new=FALSE)
    dev.off()
    ########################## END GRAFICA
    } #END for m.g  n? de metrica metrica
  save.image("QualityIndices-Clusters-OQuaREmetrics.RData")
  } #END  do.graf.global #hacer graficas estabilidad global
##########################################################
##########################################################

##########################################################
##########################################################
#   GRAFICAS ESTABILIDAD GLOBAL DE ONTOLOGIAS PARA K-CLASES 
#   RESPECTO A LAS METRICAS 
##########################################################
########################################################## 

listaFigurasGrafMtr=NULL
contadorFiguras=1

if (do.graf.metr!="n") {    #Hacer gr?ficas estabilidad global
  #Reinicia matrices de estabilidad global para (k,indice)  
  e.mat.global=NULL; nombres=NULL; i.min=NULL; i.max=NULL;
  x=NULL; x.label=NULL; x.name=NULL; y.label=NULL; 
  e.mat.global=e.global;
  nombres=names.index;
  i.min=1; i.max=k.max-(k.min-1); # recorrido para k clases del cluster
  x=seq(1,length(names.metr))  # n? de metricas
  x.label="Metrics"
  x.name=names.metr
  y.label="Global Stability Index" #paste("Global Stability Index: ",toupper(y.name),sep="")
  for (m.g in i.min:i.max) {  #Para cada n? k de clases
    g.main=NULL; leg.g=NULL;
    ymin=NULL; ymax=NULL; xmin=NULL; xmax=NULL; xleg=NULL; yleg=NULL; 
    c.max=NULL; t.linea=NULL; t.color=NULL; ymarcas=NULL; k.classes=NULL;
    xmin=min(x); xmax=max(x); 
    xleg=(xmax-xmin)*escalal;
    c.max=dim(e.mat.global[[m.g]])[2];
    ymin=min(e.mat.global[[m.g]]); ymax=1;#max(m.global[[m.g]]);
    ymarcas=round(seq(ymin,ymax,length.out=5),2)
    yleg=ymin+((ymax-ymin)/2)*seq(c.max,1,-1)/(2*c.max)
    t.linea=seq(1,c.max)     #1=solid, 2=dash, 3=dot, 4=dotdash, 5=longdash
    t.color=rep("black",c.max) #c("black","dimgrey","darkgrey","grey","lightgrey")
    #########
    k.classes=m.g+1;
    g.main=paste("Number of classes (k=",k.classes,")",sep="")
    ####################    GRAFICA EN VENTANA
    par(new=FALSE,bg="white",fg="black")
    par(mar=c(5,5,3,3))            #m?rgenes alrededor gr?fica (pulgadas)
    for (m in 1:4){  # m = 1:4 indice de establidad global c(ch, sil, dunn, db) 
      y=NULL;  y.name=NULL; 
      y=e.mat.global[[m.g]][,m]      #reordena estabilidad emparejada a las clases
      y.name=names.index[m] #substr(nombres[m],start=9,stop=length(strsplit(nombres[m],"")[[1]]))
      leg.g[m] <- paste(y.name," index",sep="")
      plot(x,y, type="l", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, 
           xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      par(new=TRUE)
      plot(x,y, type="o", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, 
           xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      legend(list(x=xleg, y=yleg[m]), legend=leg.g[m], lty=t.linea[m], col=t.color[m],
             pch=NA_integer_, xjust=0, yjust=1, seg.len=3, merge=TRUE, bty="n", cex=escalal)
      par(new=TRUE)
    } #END for  m indice estabilidad global
    mtext(side=1, text=x.label,line=4)
    mtext(side=2, text=y.label,line=2)
    axis(side=1, at=x, labels=x.name, las=3, cex.axis=escalax) #eje x
    axis(side=2, at=ymarcas, labels=ymarcas, cex.axis=escalal) #eje y
    par(new=FALSE)
    ####################
    figurename=NULL;
    figurename="Fig_STGlobal_"
    figurename <- paste(figurename,"_K-classes=",k.classes,sep="")
    ####################  Exportar GRAFICA en PDF
    listaFigurasGrafMtr[contadorFiguras]=paste(figurename,".pdf",sep="")
    contadorFiguras=contadorFiguras+1
    
    pdf(file=paste(figurename,".pdf",sep=""),width=ancho,height=alto)
    par(new=FALSE,bg="white",fg="black")
    par(mar=c(5,5,3,3))            #m?rgenes alrededor gr?fica (pulgadas)
    for (m in 1:4){  # m = 1:4 indice de establidad global c(ch, sil, dunn, db) 
      y=NULL;  y.name=NULL; 
      y=e.mat.global[[m.g]][,m]      #reordena estabilidad emparejada a las clases
      y.name=names.index[m] #substr(nombres[m],start=9,stop=length(strsplit(nombres[m],"")[[1]]))
      leg.g[m] <- paste(y.name," index",sep="")
      plot(x,y, type="l", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, 
           xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      par(new=TRUE)
      plot(x,y, type="o", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, 
           xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      legend(list(x=xleg, y=yleg[m]), legend=leg.g[m], lty=t.linea[m], col=t.color[m],
             pch=NA_integer_, xjust=0, yjust=1, seg.len=3, merge=TRUE, bty="n", cex=escalal)
      par(new=TRUE)
      } #END for  m indice estabilidad global
    mtext(side=1, text=x.label,line=4)
    mtext(side=2, text=y.label,line=2)
    axis(side=1, at=x, labels=x.name, las=3, cex.axis=escalax) #eje x
    axis(side=2, at=ymarcas, labels=ymarcas, cex.axis=escalal) #eje y
    par(new=FALSE)
    dev.off()
    ####################  Exportar GRAFICA en TIFF
    listaFigurasGrafMtr[contadorFiguras]=paste(figurename,".tif",sep="")
    contadorFiguras=contadorFiguras+1
    
    tiff(filename=paste(figurename,".tif",sep=""),width=ancho,height=alto, units="in", res=300)
    par(new=FALSE,bg="white",fg="black")
    par(mar=c(5,5,3,3))            #m?rgenes alrededor gr?fica (pulgadas)
    for (m in 1:4){  # m = 1:4 indice de establidad global c(ch, sil, dunn, db) 
      y=NULL;  y.name=NULL; 
      y=e.mat.global[[m.g]][,m]      #reordena estabilidad emparejada a las clases
      y.name=names.index[m] #substr(nombres[m],start=9,stop=length(strsplit(nombres[m],"")[[1]]))
      leg.g[m] <- paste(y.name," index",sep="")
      plot(x,y, type="l", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, 
           xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      par(new=TRUE)
      plot(x,y, type="o", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, 
           xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      legend(list(x=xleg, y=yleg[m]), legend=leg.g[m], lty=t.linea[m], col=t.color[m],
             pch=NA_integer_, xjust=0, yjust=1, seg.len=3, merge=TRUE, bty="n", cex=escalal)
      par(new=TRUE)
      } #END for  m indice estabilidad global
    mtext(side=1, text=x.label,line=4)
    mtext(side=2, text=y.label,line=2)
    axis(side=1, at=x, labels=x.name, las=3, cex.axis=escalax) #eje x
    axis(side=2, at=ymarcas, labels=ymarcas, cex.axis=escalal) #eje y
    par(new=FALSE)
    dev.off()
    ########################## END GRAFICA
  } #END for m.g  n? de k clases
  save.image("QualityIndices-Clusters-OQuaREmetrics.RData")
} #END  do.graf.metr #hacer graficas estabilidad global
##########################################################
##########################################################




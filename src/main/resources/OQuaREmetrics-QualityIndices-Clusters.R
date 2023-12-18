library(cluster)
library(ClusterStability)
library(clusterCrit)
library(fpc)
library(corrplot)

datos.bruto=NULL
names.metr=NULL
names.index=NULL
k.min=NULL
k.max=NULL
datos.bruto=frame_raw
names.metr=names(datos.bruto)[-c(1,2)]
names.index=c("ch","sil","dunn","db")
k.min=2
k.max=15

do.clusters=NULL
do.clusters="y"

if (do.clusters!="n") {
  estable=NULL
  m.global=NULL
  e.global=NULL
  i.min=NULL
  i.max=NULL
  contador=NULL
  semilla=NULL
  semilla=15555
  contador=0
  remuestreo=5
  i.min=1
  i.max=k.max-(k.min-1)
  for (i.metr in 1:length(names.metr)) {
    m.global[[i.metr]]=matrix(data=NA, nrow=i.max, ncol=4)
    for (j.k in i.min:i.max) { 
      e.res=NULL
      e.res.or=NULL
      i=NULL
      j=NULL
      contador=contador+1
      i=i.metr+2
      j=j.k+1
      set.seed(semilla)

      e.res=ClusterStability(dat=datos.bruto[,i],k=j, replicate=remuestreo, type='kmeans')
      e.res$n=contador
      e.res$n.metric=i.metr
      e.res$name.metric=names.metr[i.metr]
      e.res$n.k=j
      e.res$name.ontology=datos.bruto$Description
      e.res$km5.static=frame_static[,i]
      e.res$km5.dynamic.bs=clusterboot(datos.bruto[,i], B=remuestreo, bootmethod="boot",clustermethod=kmeansCBI,krange=5, seed=semilla)$partition
      e.res$kmk.dynamic.bs=clusterboot(datos.bruto[,i], B=remuestreo, bootmethod="boot",clustermethod=kmeansCBI,krange=j, seed=semilla)$partition

      e.res.or$centr=by(datos.bruto[,i],e.res$kmk.dynamic.bs,mean)

      for (e.res.or.i in 1:length(e.res.or$centr)) {
        e.res.or$means[which(e.res$kmk.dynamic.bs==e.res.or.i)]=e.res.or$centr[e.res.or.i]}

      e.res$kmk.dynamic.bs.or=ordered(e.res.or$means,labels=seq(1,length(e.res.or$centr)))

      estable[[contador]]=e.res
      m.global[[i.metr]][j.k,]=c(e.res$ST_global_ch,e.res$ST_global_sil,e.res$ST_global_dunn,e.res$ST_global_db)
      }
    }
  for (j.k in i.min:i.max) {
    e.global[[j.k]]=matrix(data=NA, nrow=length(names.metr), ncol=4)
    for (i.metr in 1:length(names.metr)) {
      e.global[[j.k]][i.metr,]=m.global[[i.metr]][j.k,]
      }
    }
}
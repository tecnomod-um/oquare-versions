library(fpc)

datos.bruto=NULL
names.metr=NULL
names.index=NULL
k.cl=NULL
datos.bruto=frame_raw
k.cl=5
names.metr=names(datos.bruto)[-c(1,2)]

semilla=NULL
contador=NULL
m.jac=NULL
m.stab.global=NULL
bs.values=NULL
todo.estable=NULL
semilla=15555
bs.values=c(1)
m.stab.global=matrix(data=NA, nrow=length(names.metr), ncol=length(bs.values))
contador=0

for (i.metr in 1:length(names.metr)) {
  estable=NULL
  i=NULL
  m.jac[[i.metr]]=matrix(data=NA, nrow=length(bs.values), ncol=k.cl)
  contador=contador+1
  i=i.metr+2  
  set.seed(semilla)
  estable$n.metric=i.metr
  estable$name.metric=names.metr[i.metr]
  estable$n.k=k.cl
  estable$name.ontology=datos.bruto$Description
  estable$km5.static=frame_static[,i]
  for (bs in bs.values) {
    km5=NULL
    km5$cluster=clusterboot(datos.bruto[,i], B=bs, bootmethod="boot", clustermethod=kmeansCBI, krange=k.cl, seed=semilla)
    km5$bspart=km5$cluster$partition
    km5$jac=km5$cluster$bootmean
    km5$centr=by(datos.bruto[,i],km5$bspart,mean)
    km5$jac.or=km5$jac[order(km5$centr)]
    for (km5.i in 1:length(km5$centr)) {
      km5$means[which(km5$bspart==km5.i)]=km5$centr[km5.i]
    }
    km5$bspart.or=ordered(km5$means,labels=seq(1,length(km5$centr)))
    m.jac[[i.metr]][which(bs.values==bs),]=km5$jac.or
    m.stab.global[i.metr,which(bs.values==bs)]=mean(km5$jac.or)
    estable[[which(bs.values==bs)]]=km5
  }
  todo.estable[[contador]]=estable
}
rownames(m.stab.global)=names.metr
colnames(m.stab.global)=paste("b=",bs.values,sep="")
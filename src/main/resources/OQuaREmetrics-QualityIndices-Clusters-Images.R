ancho=NULL
alto=NULL
ajuste=NULL 
escala=NULL
escalax=NULL
escalal=NULL
escalat=NULL
escalap=NULL
ancho=6
alto=4
escala=0.6
escalax=escala
escalal=0.8
ajuste=0.5
escalat=0.5
escalap=0.4

dir.create(file.path(mainDir, subDir), showWarnings = FALSE)
setwd(file.path(mainDir, subDir))

listaFigurasGrafInd=NULL
contadorFiguras=1

do.graf.ind=NULL
do.graf.global=NULL
do.graf.metr=NULL

do.graf.ind="n"
do.graf.global="y"
do.graf.metr="n" 

if (do.graf.ind!="n") {
  for (id.caso in 1:length(estable)) {
    caso=NULL
    caso.datos=NULL
    nombres=NULL
    fila=NULL
    caso=estable[[id.caso]]
    caso.datos=data.frame(caso$ST_ch, caso$ST_sil, caso$ST_dunn, caso$ST_db, caso$km5.static, caso$km5.dynamic, caso$km5.dynamic.bs, caso$kmk.dynamic.bs)
    nombres=names(caso.datos)
    fila=caso$n.k-1
    if (fila==4) {
      id.c=NULL
      for (id.c in 5:8) {
        id.e=NULL
        for (id.e in 1:4) {
          x=NULL
          y=NULL
          x.or=NULL
          x.orden=NULL
          x.marcas=NULL
          x.label=NULL
          y.label=NULL
          x.name=NULL
          y.name=NULL
          g.main=NULL
          v.line=NULL
          l.pos=NULL
          separ=NULL
          id.estab=NULL
          id.cluster=NULL
          x.or=order(caso.datos[,id.c])
          x=caso.datos[,id.c][x.or]
          y=caso.datos[,id.e][x.or]
          x.orden=order(x)
          x.name=substr(nombres[id.c],start=6,stop=length(strsplit(nombres[id.c],"")[[1]]))
          x.marcas=levels(factor(x))
          x.label=paste("Classes by: ",toupper(x.name),sep="")
          y.name=substr(nombres[id.e],start=9,stop=length(strsplit(nombres[id.e],"")[[1]]))
          y.label=paste("Stability Index: ",toupper(y.name),sep="")
          g.main=paste("Metric: ",caso$name.metric,sep="")
          v.line=by(order(x),x,max)+0.5
          l.pos=v.line-diff(c(min(x.orden),v.line))/2

          par(new=FALSE,bg="white",fg="black")
          par(mar=c(5,5,3,3))
          plot(x.orden,y,xaxt="n",type="o",xlab="",ylab="",main=g.main)
          mtext(side=1, text=x.label,line=2)
          mtext(side=2, text=y.label,line=2)
          separ=v.line[-length(v.line)]
          for (vl in separ) {abline(v=vl,lty=3)}
          axis(side=1, at=l.pos, labels=x.marcas, tcl=0, lwd.ticks=0, col="white", col.ticks="white",col.lab="black", mgp=c(0,1,1))
          
          figurename=NULL
          figurename="Fig_"
          figurename <- paste(figurename,caso$n,"_k=",caso$n.k,"_",caso$n.metric,"=",caso$name.metric,"_",x.name,"_ST=",y.name,sep="")
          
          listaFigurasGrafInd[contadorFiguras]=paste(figurename,".pdf",sep="")
          contadorFiguras=contadorFiguras+1
          
          pdf(file=paste(figurename,".pdf",sep=""),width=ancho,height=alto)
          par(new=FALSE,bg="white",fg="black")
          par(mar=c(5,5,3,3))
          plot(x.orden,y,xaxt="n",type="o",xlab="",ylab="",main=g.main)
          mtext(side=1, text=x.label,line=2)
          mtext(side=2, text=y.label,line=2)
          separ=v.line[-length(v.line)]
          for (vl in separ) {abline(v=vl,lty=3)}
          axis(side=1, at=l.pos, labels=x.marcas, tcl=0, lwd.ticks=0, col="white", col.ticks="white",col.lab="black", mgp=c(0,1,1))
          dev.off()

          listaFigurasGrafInd[contadorFiguras]=paste(figurename,".tif",sep="")
          contadorFiguras=contadorFiguras+1
          
          tiff(filename=paste(figurename,".tif",sep=""),width=ancho,height=alto, units="in", res=300)
          par(new=FALSE,bg="white",fg="black")
          par(mar=c(5,5,3,3))
          plot(x.orden,y,xaxt="n",type="o",xlab="",ylab="",main=g.main)
          mtext(side=1, text=x.label,line=2)
          mtext(side=2, text=y.label,line=2)
          separ=v.line[-length(v.line)]
          for (vl in separ) {abline(v=vl,lty=3)}
          axis(side=1, at=l.pos, labels=x.marcas, tcl=0, lwd.ticks=0, col="white", col.ticks="white",col.lab="black", mgp=c(0,1,1))
          dev.off()
        }
      } 
    }
  }
}

listaFigurasGrafGlobal=NULL
contadorFiguras=1

if (do.graf.global!="n") {
  mat.global=NULL
  nombres=NULL
  mat.global=m.global
  nombres=names.index
  for (m.g in 1:(length(names.metr))) {
    x=NULL
    x.label=NULL
    x.name=NULL
    y.label=NULL
    g.main=NULL
    leg.g=NULL
    x=seq(2,15)

    ymin=NULL
    ymax=NULL
    xmin=NULL
    xmax=NULL
    xleg=NULL
    yleg=NULL
    c.max=NULL
    t.linea=NULL
    t.color=NULL
    ymarcas=NULL
    xmin=min(x)
    xmax=max(x)
    xleg=(xmax-xmin)*escalal
    c.max=dim(mat.global[[m.g]])[2]
    ymin=min(mat.global[[m.g]])
    ymax=1
    ymarcas=round(seq(ymin,ymax,length.out=5),2)
    yleg=ymin+((ymax-ymin)/2)*seq(c.max,1,-1)/(2*c.max)
    t.linea=seq(1,c.max)
    t.color=rep("black",c.max)

    x.label="Number of classes (k)"
    x.name=names.metr[m.g]
    y.label="Global Stability Index"
    g.main=paste("Metric: ",x.name,sep="")
    
    par(new=FALSE,bg="white",fg="black")
    par(mar=c(5,5,3,3))
    for (m in 1:4) {
      y=NULL
      y.name=NULL
      y=mat.global[[m.g]][,m]
      y.name=names.index[m]
      leg.g[m] <- paste(y.name," index",sep="")
      plot(x,y, type="l", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      par(new=TRUE)
      plot(x,y, type="o", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      legend(list(x=xleg, y=yleg[m]), legend=leg.g[m], lty=t.linea[m], col=t.color[m], pch=NA_integer_, xjust=0, yjust=1, seg.len=3, merge=TRUE, bty="n", cex=escalal)
      par(new=TRUE)
    }
    mtext(side=1, text=x.label,line=2)
    mtext(side=2, text=y.label,line=2)
    axis(side=1, at=x, labels=x)
    axis(side=2, at=ymarcas, labels=ymarcas)
    par(new=FALSE)

    figurename=NULL
    figurename="Fig_STGlobal_"
    figurename <- paste(figurename,"_Metric=",x.name,sep="")

    listaFigurasGrafGlobal[contadorFiguras]=paste(figurename,".pdf",sep="")
    contadorFiguras=contadorFiguras+1
    
    pdf(file=paste(figurename,".pdf",sep=""),width=ancho,height=alto)
    par(new=FALSE,bg="white",fg="black")
    par(mar=c(5,5,3,3))
    for (m in 1:4) { 
      y=NULL
      y.name=NULL
      y=mat.global[[m.g]][,m]
      y.name=names.index[m]
      leg.g[m] <- paste(y.name," index",sep="")
      plot(x,y, type="l", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      par(new=TRUE)
      plot(x,y, type="o", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      legend(list(x=xleg, y=yleg[m]), legend=leg.g[m], lty=t.linea[m], col=t.color[m], pch=NA_integer_, xjust=0, yjust=1, seg.len=3, merge=TRUE, bty="n", cex=escalal)
      par(new=TRUE)
    }
    mtext(side=1, text=x.label,line=2)
    mtext(side=2, text=y.label,line=2)
    axis(side=1, at=x, labels=x)
    axis(side=2, at=ymarcas, labels=ymarcas)
    par(new=FALSE)
    dev.off()
    
    listaFigurasGrafGlobal[contadorFiguras]=paste(figurename,".tif",sep="")
    contadorFiguras=contadorFiguras+1
    
    tiff(filename=paste(figurename,".tif",sep=""),width=ancho,height=alto, units="in", res=300)
    par(new=FALSE,bg="white",fg="black")
    par(mar=c(5,5,3,3))
    for (m in 1:4) { 
      y=NULL
      y.name=NULL 
      y=mat.global[[m.g]][,m]
      y.name=names.index[m]
      leg.g[m] <- paste(y.name," index",sep="")
      plot(x,y, type="l", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      par(new=TRUE)
      plot(x,y, type="o", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      legend(list(x=xleg, y=yleg[m]), legend=leg.g[m], lty=t.linea[m], col=t.color[m], pch=NA_integer_, xjust=0, yjust=1, seg.len=3, merge=TRUE, bty="n", cex=escalal)
      par(new=TRUE)
    }
    mtext(side=1, text=x.label,line=2)
    mtext(side=2, text=y.label,line=2)
    axis(side=1, at=x, labels=x)
    axis(side=2, at=ymarcas, labels=ymarcas)
    par(new=FALSE)
    dev.off()
    
  }
}

listaFigurasGrafMtr=NULL
contadorFiguras=1

if (do.graf.metr!="n") {
  e.mat.global=NULL
  nombres=NULL
  i.min=NULL
  i.max=NULL
  x=NULL
  x.label=NULL
  x.name=NULL
  y.label=NULL
  e.mat.global=e.global
  nombres=names.index
  i.min=1
  i.max=k.max-(k.min-1)
  x=seq(1,length(names.metr))
  x.label="Metrics"
  x.name=names.metr
  y.label="Global Stability Index"
  for (m.g in i.min:i.max) {
    g.main=NULL
    leg.g=NULL
    ymin=NULL
    ymax=NULL
    xmin=NULL
    xmax=NULL
    xleg=NULL
    yleg=NULL
    c.max=NULL
    t.linea=NULL
    t.color=NULL
    ymarcas=NULL
    k.classes=NULL
    xmin=min(x)
    xmax=max(x)
    xleg=(xmax-xmin)*escalal
    c.max=dim(e.mat.global[[m.g]])[2]
    ymin=min(e.mat.global[[m.g]])
    ymax=1
    ymarcas=round(seq(ymin,ymax,length.out=5),2)
    yleg=ymin+((ymax-ymin)/2)*seq(c.max,1,-1)/(2*c.max)
    t.linea=seq(1,c.max)
    t.color=rep("black",c.max)

    k.classes=m.g+1
    g.main=paste("Number of classes (k=",k.classes,")",sep="")

    par(new=FALSE,bg="white",fg="black")
    par(mar=c(5,5,3,3))
    for (m in 1:4) { 
      y=NULL
      y.name=NULL 
      y=e.mat.global[[m.g]][,m]
      y.name=names.index[m]
      leg.g[m] <- paste(y.name," index",sep="")
      plot(x,y, type="l", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      par(new=TRUE)
      plot(x,y, type="o", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      legend(list(x=xleg, y=yleg[m]), legend=leg.g[m], lty=t.linea[m], col=t.color[m], pch=NA_integer_, xjust=0, yjust=1, seg.len=3, merge=TRUE, bty="n", cex=escalal)
      par(new=TRUE)
    }
    mtext(side=1, text=x.label,line=4)
    mtext(side=2, text=y.label,line=2)
    axis(side=1, at=x, labels=x.name, las=3, cex.axis=escalax)
    axis(side=2, at=ymarcas, labels=ymarcas, cex.axis=escalal)
    par(new=FALSE)

    figurename=NULL
    figurename="Fig_STGlobal_"
    figurename <- paste(figurename,"_K-classes=",k.classes,sep="")

    listaFigurasGrafMtr[contadorFiguras]=paste(figurename,".pdf",sep="")
    contadorFiguras=contadorFiguras+1
    
    pdf(file=paste(figurename,".pdf",sep=""),width=ancho,height=alto)
    par(new=FALSE,bg="white",fg="black")
    par(mar=c(5,5,3,3))
    for (m in 1:4) {
      y=NULL
      y.name=NULL
      y=e.mat.global[[m.g]][,m]
      y.name=names.index[m]
      leg.g[m] <- paste(y.name," index",sep="")
      plot(x,y, type="l", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      par(new=TRUE)
      plot(x,y, type="o", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      legend(list(x=xleg, y=yleg[m]), legend=leg.g[m], lty=t.linea[m], col=t.color[m], pch=NA_integer_, xjust=0, yjust=1, seg.len=3, merge=TRUE, bty="n", cex=escalal)
      par(new=TRUE)
    }
    mtext(side=1, text=x.label,line=4)
    mtext(side=2, text=y.label,line=2)
    axis(side=1, at=x, labels=x.name, las=3, cex.axis=escalax)
    axis(side=2, at=ymarcas, labels=ymarcas, cex.axis=escalal)
    par(new=FALSE)
    dev.off()
    
    listaFigurasGrafMtr[contadorFiguras]=paste(figurename,".tif",sep="")
    contadorFiguras=contadorFiguras+1
    
    tiff(filename=paste(figurename,".tif",sep=""),width=ancho,height=alto, units="in", res=300)
    par(new=FALSE,bg="white",fg="black")
    par(mar=c(5,5,3,3))
    for (m in 1:4) {
      y=NULL
      y.name=NULL
      y=e.mat.global[[m.g]][,m]
      y.name=names.index[m]
      leg.g[m] <- paste(y.name," index",sep="")
      plot(x,y, type="l", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      par(new=TRUE)
      plot(x,y, type="o", xaxt="n", yaxt="n", xlab="", ylab="", main=g.main, xlim=c(xmin,xmax), ylim=c(ymin,ymax), lty=t.linea[m], col=t.color[m])
      legend(list(x=xleg, y=yleg[m]), legend=leg.g[m], lty=t.linea[m], col=t.color[m], pch=NA_integer_, xjust=0, yjust=1, seg.len=3, merge=TRUE, bty="n", cex=escalal)
      par(new=TRUE)
    }
    mtext(side=1, text=x.label,line=4)
    mtext(side=2, text=y.label,line=2)
    axis(side=1, at=x, labels=x.name, las=3, cex.axis=escalax)
    axis(side=2, at=ymarcas, labels=ymarcas, cex.axis=escalal)
    par(new=FALSE)
    dev.off()
  }
}
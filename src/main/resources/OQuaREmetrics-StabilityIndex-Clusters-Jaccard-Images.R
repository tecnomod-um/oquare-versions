
library(grDevices)

ancho=NULL
alto=NULL
ajuste=NULL
escala=NULL
escalax=NULL
escalal=NULL
escalat=NULL
escalap=NULL
listaFiguras=NULL
figurename=NULL

ancho=6
alto=4
escala=0.6
escalax=escala
ajuste=0.5
escalat=0.5
escalap=0.4
contadorFiguras=1
figurename="Fig_GlobalStability"

mainDir="/tmp"
subDir="r-tmp"
dir.create(file.path(mainDir, subDir), showWarnings = FALSE)
setwd(file.path(mainDir, subDir))

colores <- c("black", "blue", "red", "darkgreen", "orange", "magenta", "gray")
ltype <- c(1, 2, 3, 4, 3, 4, 6) 

stype <- c("o", "l")
pchtype <- c(1, 2, 3, 4, 5, 5)
par(new=FALSE,bg="white",fg="black")
par(mar=c(5,5,3,3))
xnames=names.metr
ynames="Global Stability Indices"
plot(m.stab.global[,1], main="", axes=TRUE, col.axis="white", xlim=c(1,19), xlab="", ylim=c(0.65,0.87), ylab=ynames, col=colores[1],type="o", lwd=1, lty=ltype[1])
axis(1,at=1:19,labels=xnames,las=2,cex.axis=0.75)
axis(2,las=3,cex.axis=0.75)
labels <- c("b=50","b=100","b=500","b=1000")
legend("bottomright", legend=labels, inset=.01, lwd=1, lty=ltype[1:4], col=colores[1:4], cex=0.7, pch=pchtype[1:4])

listaFiguras[contadorFiguras]=paste(figurename,".pdf",sep="")
contadorFiguras=contadorFiguras+1

pdf(file=paste(figurename,".pdf",sep=""),width=ancho,height=alto)
par(new=FALSE,bg="white",fg="black")
par(mar=c(5,5,3,3))
xnames=names.metr
ynames="Global Stability Indices"
plot(m.stab.global[,1], main="", axes=TRUE, col.axis="white", xlim=c(1,19), xlab="", ylim=c(0.65,0.87), ylab=ynames, col=colores[1],type="o", lwd=1, lty=ltype[1])
axis(1,at=1:19,labels=xnames,las=2,cex.axis=0.75)
axis(2,las=3,cex.axis=0.75)
labels <- c("b=50","b=100","b=500","b=1000")
legend("bottomright", legend=labels, inset=.01, lwd=1, lty=ltype[1:4], col=colores[1:4], cex=0.7, pch=pchtype[1:4])
dev.off()

listaFiguras[contadorFiguras]=paste(figurename,".png",sep="")
contadorFiguras=contadorFiguras+1

png(file=paste(figurename,".png",sep=""),width=ancho,height=ancho,unit="in",res=600)
par(new=FALSE,bg="white",fg="black")
par(mar=c(5,5,3,3))
xnames=names.metr
ynames="Global Stability Indices"
plot(m.stab.global[,1], main="", axes=TRUE, col.axis="white", xlim=c(1,19), xlab="", ylim=c(0.65,0.87), ylab=ynames, col=colores[1],type="o", lwd=1, lty=ltype[1])
axis(1,at=1:19,labels=xnames,las=2,cex.axis=0.75)
axis(2,las=3,cex.axis=0.75)
labels <- c("b=50","b=100","b=500","b=1000")
legend("bottomright", legend=labels, inset=.01, lwd=1, lty=ltype[1:4], col=colores[1:4], cex=0.7, pch=pchtype[1:4])
dev.off()

listaFiguras[contadorFiguras]=paste(figurename,".jpeg",sep="")
contadorFiguras=contadorFiguras+1

jpeg(file=paste(figurename,".jpeg",sep=""),width=ancho,height=ancho,unit="in",res=600)
par(new=FALSE,bg="white",fg="black")
par(mar=c(5,5,3,3))
xnames=names.metr
ynames="Global Stability Indices"
plot(m.stab.global[,1], main="", axes=TRUE, col.axis="white", xlim=c(1,19), xlab="", ylim=c(0.65,0.87), ylab=ynames, col=colores[1],type="o", lwd=1, lty=ltype[1])
axis(1,at=1:19,labels=xnames,las=2,cex.axis=0.75)
axis(2,las=3,cex.axis=0.75)
labels <- c("b=50","b=100","b=500","b=1000")
legend("bottomright", legend=labels, inset=.01, lwd=1, lty=ltype[1:4], col=colores[1:4], cex=0.7, pch=pchtype[1:4])
dev.off()


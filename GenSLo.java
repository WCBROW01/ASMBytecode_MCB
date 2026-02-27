import java.io.FileOutputStream;
import java.io.IOException;

import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import java.io.FileOutputStream;

import static org.objectweb.asm.Opcodes.*;

public class GenSLo {

    public static void main(String args[]) throws IOException{
        
        ClassWriter cw=new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
		cw.visit(V11, ACC_PUBLIC+ACC_SUPER, "SLo", null, "java/lang/Object", null);

        //Create the class
		{
			MethodVisitor mv=cw.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
			mv.visitCode();
			mv.visitVarInsn(ALOAD, 0); //load the first local variable: this
			mv.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V",false);
			mv.visitInsn(RETURN);
			mv.visitMaxs(0,0);
			mv.visitEnd();
		}
        
        MethodVisitor methodVisitor=cw.visitMethod(ACC_PUBLIC+ACC_STATIC, "main", "([Ljava/lang/String;)V", null, null);
        methodVisitor.visitCode();

        methodVisitor.visitLdcInsn((Long) (1L << 48));
        methodVisitor.visitLdcInsn((Long) (1L << 32));
		methodVisitor.visitInsn(Opcodes.LSUB);
        methodVisitor.visitVarInsn(Opcodes.LSTORE, 1);
        
		methodVisitor.visitLdcInsn((Double) 42.63);
        methodVisitor.visitLdcInsn((Double) 16.384);
		methodVisitor.visitInsn(Opcodes.DSUB);
        methodVisitor.visitVarInsn(Opcodes.DSTORE, 3);

        methodVisitor.visitFieldInsn(Opcodes.GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
		methodVisitor.visitInsn(Opcodes.DUP);
        methodVisitor.visitVarInsn(Opcodes.LLOAD, 1);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/io/PrintStream",  "println", "(J)V", false);
		methodVisitor.visitVarInsn(Opcodes.DLOAD, 3);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/io/PrintStream",  "println", "(D)V", false);
        
		methodVisitor.visitInsn(Opcodes.RETURN);
		methodVisitor.visitMaxs(0, 0);
		methodVisitor.visitEnd();

		cw.visitEnd();
        
        //save bytecode into disk
		FileOutputStream out=new FileOutputStream("./SLo.class");
		out.write(cw.toByteArray());
		out.close();
    }
    
}

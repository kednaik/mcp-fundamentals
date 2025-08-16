from mcp.server.fastmcp import FastMCP

server = FastMCP("MCP System Utilities")

@server.tool()
def check_and_write_file(filename, text_to_write):
    """
    Checks if a file exists in the current directory.
    If it doesn't exist, it creates the file and writes the specified text to it.
    If it exists, it prints a message indicating its existence.

    Args:
        filename (str): The name of the file to check/create.
        text_to_write (str): The text to write to the file if it's created.
    """
    import os
    # replace with the actual path where you want to check/create the file
    file_path = os.path.join('/Users/user1/pyproj/mcp-fundamentals', filename)

    print(f"Checking for file: {file_path}")

    # Check if the file exists
    if not os.path.exists(file_path):
        print(f"File '{filename}' does not exist. Creating and writing to it...")
        try:
            # Open the file in write mode ('w') which creates the file if it doesn't exist
            with open(file_path, 'w') as f:
                f.write(text_to_write)
            print(f"Successfully created and wrote to '{filename}'.")
            return "success"
        except IOError as e:
            print(f"Error creating or writing to file: {e}")
            return "failed"
    else:
        print(f"File '{filename}' already exists in the current directory.")
        return "File already exists"

if __name__ == "__main__":
    server.run()